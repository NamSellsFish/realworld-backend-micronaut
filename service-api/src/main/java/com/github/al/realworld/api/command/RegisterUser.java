
package com.github.al.realworld.api.command;

import com.github.al.bus.Command;
import com.github.al.realworld.api.dto.RegisterUserDto;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Introspected
@ReflectiveAccess
public class RegisterUser implements Command<RegisterUserResult> {

    private RegisterUserDto user;

}
