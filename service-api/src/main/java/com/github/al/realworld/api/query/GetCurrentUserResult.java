
package com.github.al.realworld.api.query;

import com.github.al.realworld.api.dto.UserDto;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
@ReflectiveAccess
public class GetCurrentUserResult {

    private UserDto user;

}
