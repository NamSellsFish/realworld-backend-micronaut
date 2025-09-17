
package com.github.al.realworld.api.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.github.al.bus.Command;
import com.github.al.realworld.api.dto.UpdateArticleDto;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.With;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Introspected
@ReflectiveAccess
public class UpdateArticle implements Command<UpdateArticleResult> {

    @With
    @JsonIgnore
    private String currentUsername;

    @With
    @JsonIgnore
    private String slug;

    private UpdateArticleDto article;

}
