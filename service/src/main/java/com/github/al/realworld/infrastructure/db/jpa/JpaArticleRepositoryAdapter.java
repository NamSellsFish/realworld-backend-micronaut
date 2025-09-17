
package com.github.al.realworld.infrastructure.db.jpa;

import com.github.al.realworld.domain.model.Article;
import com.github.al.realworld.domain.repository.ArticleRepository;
import io.micronaut.data.model.Pageable;
import io.micronaut.data.model.Sort;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import jakarta.inject.Singleton;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Singleton
public class JpaArticleRepositoryAdapter implements ArticleRepository {

    private final DataArticleRepository repository;

    @Override
    public Optional<Article> findBySlug(String slug) {
        return repository.findBySlug(slug);
    }

    @Override
    public Optional<Article> findByTitle(String title) {
        return repository.findByTitle(title);
    }

    @Override
    public List<Article> findByFilters(String tag, String author, String favorited, Integer limit, Integer offset) {
        OffsetBasedPageable pageable = new OffsetBasedPageable(limit, offset, Sort.of(Sort.Order.desc("createdAt")));
        return repository.findByFilters(tag, author, favorited, pageable);
    }

    @Override
    public List<Article> findByFollowees(List<UUID> followees, Integer limit, Integer offset) {
        OffsetBasedPageable pageable = new OffsetBasedPageable(limit, offset, Sort.of(Sort.Order.desc("createdAt")));
        return repository.findByFollowees(followees, pageable);
    }

    @Override
    public void delete(Article article) {
        repository.delete(article);
    }

    @Override
    public Article save(Article article) {
        if (repository.existsById(article.getId())) {
            return repository.update(article);
        }
        return repository.save(article);
    }

    @RequiredArgsConstructor
    @Getter
    private static class OffsetBasedPageable implements Pageable {
        private final int size;
        private int number;
        private final long offset;
        private final Sort sort;
    }

}
