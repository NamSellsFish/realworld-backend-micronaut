
package com.github.al.realworld.infrastructure.db.jpa;

import com.github.al.realworld.domain.model.Article;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.model.Pageable;
import io.micronaut.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DataArticleRepository extends CrudRepository<Article, UUID> {

    Optional<Article> findBySlug(String slug);

    Optional<Article> findByTitle(String title);

    @Query("SELECT DISTINCT article_ FROM Article article_ " +
            "LEFT JOIN article_.tags t " +
            "LEFT JOIN article_.author p " +
            "LEFT JOIN article_.favoredUsers f " +
            "WHERE " +
            "(:tag IS NULL OR t.name = :tag) AND " +
            "(:author IS NULL OR p.username = :author) AND " +
            "(:favorited IS NULL OR f.username = :favorited)")
    List<Article> findByFilters(@Nullable String tag,
                                @Nullable String author,
                                @Nullable String favorited,
                                Pageable pageable);

    @Query("SELECT article_ FROM Article article_ JOIN article_.author au WHERE au.id IN :followees")
    List<Article> findByFollowees(List<UUID> followees, Pageable pageable);

}
