
package com.github.al.realworld.infrastructure.config;

import io.micronaut.context.annotation.Factory;
import io.micronaut.security.token.bearer.BearerTokenConfigurationProperties;
import io.micronaut.security.token.bearer.BearerTokenReader;
import jakarta.inject.Singleton;

@Factory
public class SecurityConfig {

    @Singleton
    public BearerTokenReader tokenPrefixBearerTokenReader() {
        var properties = new BearerTokenConfigurationProperties();
        properties.setPrefix("Token");
        return new BearerTokenReader(properties);
    }

}
