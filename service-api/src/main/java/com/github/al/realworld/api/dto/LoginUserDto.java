
package com.github.al.realworld.api.dto;

import io.micronaut.core.annotation.ReflectiveAccess;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@ReflectiveAccess
public class LoginUserDto {

    @Email
    private String email;

    @NotBlank
    private String password;

}
