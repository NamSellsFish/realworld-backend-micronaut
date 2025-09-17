
package com.github.al.realworld.application.service;

import com.github.al.realworld.domain.model.User;
import io.micronaut.security.authentication.ServerAuthentication;
import io.micronaut.security.token.generator.AccessRefreshTokenGenerator;
import io.micronaut.security.token.render.AccessRefreshToken;
import jakarta.inject.Singleton;

@Singleton
public class DefaultJwtService implements JwtService {

    private final AccessRefreshTokenGenerator tokenGenerator;

    public DefaultJwtService(AccessRefreshTokenGenerator tokenGenerator) {
        this.tokenGenerator = tokenGenerator;
    }

    @Override
    public String getToken(User user) {
        ServerAuthentication authentication = new ServerAuthentication(user.getUsername(), null, null);
        return tokenGenerator.generate(authentication).map(AccessRefreshToken::getAccessToken).orElse(null);
    }
}
