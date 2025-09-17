
package com.github.al.realworld.application.command;

import com.github.al.bus.CommandHandler;
import com.github.al.realworld.api.command.UpdateUser;
import com.github.al.realworld.api.command.UpdateUserResult;
import com.github.al.realworld.api.dto.UpdateUserDto;
import com.github.al.realworld.application.UserAssembler;
import com.github.al.realworld.application.service.JwtService;
import com.github.al.realworld.application.service.PasswordEncoder;
import com.github.al.realworld.domain.model.User;
import com.github.al.realworld.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;

import static com.github.al.realworld.application.exception.Exceptions.badRequest;
import static com.github.al.realworld.application.exception.Exceptions.notFound;

@RequiredArgsConstructor
@Singleton
public class UpdateUserHandler implements CommandHandler<UpdateUserResult, UpdateUser> {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;

    @Transactional
    @Override
    public UpdateUserResult handle(UpdateUser command) {
        User user = userRepository.findByUsername(command.getCurrentUsername())
                .orElseThrow(() -> notFound("user [name=%s] does not exist", command.getCurrentUsername()));

        UpdateUserDto data = command.getUser();
        if (data.getUsername() != null
                && !data.getUsername().equals(user.getUsername())
                && userRepository.findByUsername(data.getUsername()).isPresent()) {
            throw badRequest("user [name=%s] already exists", data.getUsername());
        }

        if (data.getEmail() != null
                && !data.getEmail().equals(user.getEmail())
                && userRepository.findByEmail(data.getEmail()).isPresent()) {
            throw badRequest("user [email=%s] already exists", data.getEmail());
        }

        User alteredUser = user.toBuilder()
                .email(data.getEmail() != null ? data.getEmail() : user.getEmail())
                .username(data.getUsername() != null ? data.getUsername() : user.getUsername())
                .password(data.getPassword() != null ? encoder.encode(data.getPassword()) : user.getPassword())
                .bio(data.getBio() != null ? data.getBio() : user.getBio())
                .image(data.getImage() != null ? data.getImage() : user.getImage())
                .build();

        User savedUser = userRepository.save(alteredUser);

        return new UpdateUserResult(UserAssembler.assemble(savedUser, jwtService));
    }

}
