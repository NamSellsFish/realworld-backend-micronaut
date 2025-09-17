
package com.github.al.realworld.api.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.github.al.bus.Command;
import com.github.al.realworld.api.dto.UpdateUserDto;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.With;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Introspected
@ReflectiveAccess
public class UpdateUser implements Command<UpdateUserResult> {

    @With
    @JsonIgnore
    private String currentUsername;

    private UpdateUserDto user;

}
