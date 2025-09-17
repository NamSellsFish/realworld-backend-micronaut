
package com.github.al.realworld.infrastructure.db.jpa;

import com.github.al.realworld.domain.model.FollowRelation;
import com.github.al.realworld.domain.model.User;
import com.github.al.realworld.domain.repository.FollowRelationRepository;
import lombok.RequiredArgsConstructor;

import jakarta.inject.Singleton;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Singleton
public class JpaFollowRelationRepositoryAdapter implements FollowRelationRepository {

    private final DataFollowRelationRepository repository;

    @Override
    public FollowRelation save(FollowRelation entity) {
        return repository.save(entity);
    }

    @Override
    public List<FollowRelation> findByFollowerId(UUID followerId) {
        return repository.findByFollowerId(followerId);
    }

    @Override
    public List<FollowRelation> findByFolloweeId(UUID followeeId) {
        return repository.findByFolloweeId(followeeId);
    }

    @Override
    public void deleteByFollowerAndFollowee(User follower, User followee) {
        repository.deleteByFollowerAndFollowee(follower, followee);
    }
}
