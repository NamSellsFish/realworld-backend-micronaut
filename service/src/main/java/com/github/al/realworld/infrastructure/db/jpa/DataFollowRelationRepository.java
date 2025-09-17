
package com.github.al.realworld.infrastructure.db.jpa;

import com.github.al.realworld.domain.model.FollowRelation;
import com.github.al.realworld.domain.model.FollowRelationId;
import com.github.al.realworld.domain.model.User;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DataFollowRelationRepository extends CrudRepository<FollowRelation, FollowRelationId> {

    List<FollowRelation> findByFollowerId(UUID followerId);

    List<FollowRelation> findByFolloweeId(UUID followeeId);

    void deleteByFollowerAndFollowee(User follower, User followee);

}
