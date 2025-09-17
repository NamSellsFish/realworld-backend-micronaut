
package com.github.al.realworld.api.dto;

import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@ReflectiveAccess
public class UserDto {

    private String email;
    private String token;
    private String username;
    private String bio;
    private String image;

}
