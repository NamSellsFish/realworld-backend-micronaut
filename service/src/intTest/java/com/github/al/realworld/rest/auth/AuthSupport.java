
package com.github.al.realworld.rest.auth;

import com.github.al.realworld.api.command.LoginUser;
import com.github.al.realworld.api.command.LoginUserResult;
import com.github.al.realworld.api.command.RegisterUser;
import com.github.al.realworld.api.dto.LoginUserDto;
import com.github.al.realworld.api.dto.RegisterUserDto;
import com.github.al.realworld.api.operation.UserClient;
import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.event.annotation.EventListener;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Singleton
public class AuthSupport {

    private static AuthSupport INSTANCE;

    @Inject
    private UserClient userClient;

    @EventListener
    void onStartup(StartupEvent event) {
        INSTANCE = this;
    }

    public static RegisteredUser register() {
        String uuid = UUID.randomUUID().toString();
        return register(uuid, email(uuid), uuid);
    }

    public static RegisteredUser register(String username, String email, String password) {
        RegisterUserDto data = RegisterUserDto.builder()
                .username(username)
                .email(email)
                .password(password)
                .build();
        INSTANCE.userClient.register(new RegisterUser(data));
        return new RegisteredUser(email, username, password);
    }

    private static String email(String uuid) {
        return uuid + "@ex.com";
    }

    public static void login(String cred) {
        login(email(cred), cred);
    }

    public static void login(String email, String password) {
        LoginUserResult result = INSTANCE.userClient.login(new LoginUser(new LoginUserDto(email, password)));
        TokenHolder.token = result.getUser().getToken();
    }

    public static void logout() {
        TokenHolder.token = null;
    }

    public static class TokenHolder {
        public static String token;
    }

    @AllArgsConstructor
    @Getter
    public static class RegisteredUser {
        private String email;
        private String username;
        private String password;

        public RegisteredUser login() {
            AuthSupport.login(email, password);
            return this;
        }
    }

}
