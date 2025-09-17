
package com.github.al.realworld.domain.repository;

import com.github.al.realworld.domain.model.Article;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ArticleRepository {

    Optional<Article> findBySlug(String slug);

    Optional<Article> findByTitle(String title);

    List<Article> findByFilters(String tag, String author, String favorited, Integer limit, Integer offset);

    List<Article> findByFollowees(List<UUID> followees, Integer limit, Integer offset);

    void delete(Article article);

    Article save(Article article);
}
