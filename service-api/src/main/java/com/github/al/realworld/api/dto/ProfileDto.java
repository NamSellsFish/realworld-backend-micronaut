
package com.github.al.realworld.api.dto;

import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@ReflectiveAccess
public class ProfileDto {

    private String username;
    private String bio;
    private String image;
    private Boolean following;

}
