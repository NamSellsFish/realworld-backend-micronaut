
package com.github.al.realworld.rest.auth;

import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MutableHttpRequest;
import io.micronaut.http.annotation.Filter;
import io.micronaut.http.filter.ClientFilterChain;
import io.micronaut.http.filter.HttpClientFilter;
import org.reactivestreams.Publisher;

@Filter("/**")
public class AuthFilter implements HttpClientFilter {

    @Override
    public Publisher<? extends HttpResponse<?>> doFilter(MutableHttpRequest<?> request, ClientFilterChain chain) {
        String token = AuthSupport.TokenHolder.token;
        if (token != null) {
            request.header(HttpHeaders.AUTHORIZATION, "Token " + token);
        }
        return chain.proceed(request);
    }

}
