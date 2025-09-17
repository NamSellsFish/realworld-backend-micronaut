
package com.github.al.realworld.api.query;

import com.github.al.realworld.api.dto.ArticleDto;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
@ReflectiveAccess
public class GetArticleResult {

    private ArticleDto article;

}
