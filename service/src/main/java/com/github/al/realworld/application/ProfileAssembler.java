
package com.github.al.realworld.application;

import com.github.al.realworld.api.dto.ProfileDto;
import com.github.al.realworld.domain.model.User;

public class ProfileAssembler {

    public static ProfileDto assemble(User user, User currentUser) {
        boolean isFollow = currentUser != null && user.getFollowers().stream()
                .map(followRelation -> followRelation.getFollower().getId())
                .anyMatch(uuid -> uuid.equals(currentUser.getId()));
        return new ProfileDto(user.getUsername(), user.getBio(), user.getImage(), isFollow);
    }

}
