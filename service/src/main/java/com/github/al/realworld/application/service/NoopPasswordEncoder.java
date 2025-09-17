
package com.github.al.realworld.application.service;

import jakarta.inject.Singleton;
import java.util.Objects;

@Singleton
public class NoopPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(String rawPassword) {
        return rawPassword;
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return Objects.equals(rawPassword, encodedPassword);
    }
}
