
package com.github.al.realworld.domain.repository;

import com.github.al.realworld.domain.model.FollowRelation;
import com.github.al.realworld.domain.model.User;

import java.util.List;
import java.util.UUID;

public interface FollowRelationRepository {

    FollowRelation save(FollowRelation entity);

    List<FollowRelation> findByFollowerId(UUID followerId);

    List<FollowRelation> findByFolloweeId(UUID followeeId);

    void deleteByFollowerAndFollowee(User follower, User followee);

}
