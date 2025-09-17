
package com.github.al.realworld.api.operation;

import com.github.al.realworld.api.command.AddComment;
import com.github.al.realworld.api.command.AddCommentResult;
import com.github.al.realworld.api.command.CreateArticle;
import com.github.al.realworld.api.command.CreateArticleResult;
import com.github.al.realworld.api.command.FavoriteArticleResult;
import com.github.al.realworld.api.command.UnfavoriteArticleResult;
import com.github.al.realworld.api.command.UpdateArticle;
import com.github.al.realworld.api.command.UpdateArticleResult;
import com.github.al.realworld.api.query.GetArticleResult;
import com.github.al.realworld.api.query.GetArticlesResult;
import com.github.al.realworld.api.query.GetCommentResult;
import com.github.al.realworld.api.query.GetCommentsResult;
import com.github.al.realworld.api.query.GetFeedResult;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.http.annotation.Status;

import jakarta.validation.Valid;

public interface ArticleOperations {

    @Get("/articles{?tag,author,favorited,limit,offset}")
    GetArticlesResult findByFilters(@QueryValue(value = "tag") @Nullable String tag,
                                    @QueryValue(value = "author") @Nullable String author,
                                    @QueryValue(value = "favourited") @Nullable String favorited,
                                    @QueryValue(value = "limit", defaultValue = "20") Integer limit,
                                    @QueryValue(value = "offset", defaultValue = "0") Integer offset);

    @Status(HttpStatus.CREATED)
    @Post("/articles")
    CreateArticleResult create(@Valid @Body CreateArticle command);

    @Get("/articles/feed")
    GetFeedResult feed(@QueryValue(value = "limit", defaultValue = "20") Integer limit,
                       @QueryValue(value = "offset", defaultValue = "0") Integer offset);

    @Get("/articles/{slug}")
    GetArticleResult findBySlug(@PathVariable("slug") String slug);

    @Put("/articles/{slug}")
    UpdateArticleResult updateBySlug(@PathVariable("slug") String slug, @Valid @Body UpdateArticle command);

    @Status(HttpStatus.NO_CONTENT)
    @Delete("/articles/{slug}")
    void deleteBySlug(@PathVariable("slug") String slug);

    @Post("/articles/{slug}/favorite")
    FavoriteArticleResult favorite(@PathVariable("slug") String slug);

    @Delete("/articles/{slug}/favorite")
    UnfavoriteArticleResult unfavorite(@PathVariable("slug") String slug);

    @Get("/articles/{slug}/comments")
    GetCommentsResult findAllComments(@PathVariable("slug") String slug);

    @Get("/articles/{slug}/comments/{id}")
    GetCommentResult findComment(@PathVariable("slug") String slug, @PathVariable("id") Long id);

    @Post("/articles/{slug}/comments")
    AddCommentResult addComment(@PathVariable("slug") String slug, @Valid @Body AddComment command);

    @Status(HttpStatus.NO_CONTENT)
    @Delete("/articles/{slug}/comments/{id}")
    void deleteComment(@PathVariable("slug") String slug, @PathVariable("id") Long id);

}
