
package com.github.al.realworld.application.service;

import com.github.al.realworld.domain.model.User;

public interface JwtService {

    String getToken(User user);

}
