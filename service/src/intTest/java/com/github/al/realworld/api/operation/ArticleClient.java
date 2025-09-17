
package com.github.al.realworld.api.operation;

import io.micronaut.http.client.annotation.Client;

@Client("${api.version}")
public interface ArticleClient extends ArticleOperations {
}
