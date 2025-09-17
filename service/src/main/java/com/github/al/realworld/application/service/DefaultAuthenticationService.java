
package com.github.al.realworld.application.service;

import io.micronaut.security.utils.SecurityService;
import lombok.RequiredArgsConstructor;

import jakarta.inject.Singleton;

@RequiredArgsConstructor
@Singleton
public class DefaultAuthenticationService implements AuthenticationService {

    private final SecurityService securityService;

    @Override
    public String currentUsername() {
        return securityService.username().orElse(null);
    }

}
