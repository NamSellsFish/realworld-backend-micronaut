
package com.github.al.realworld.api.command;

import com.github.al.realworld.api.dto.ArticleDto;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Introspected
@ReflectiveAccess
@Getter
public class UnfavoriteArticleResult {

    private ArticleDto article;

}
