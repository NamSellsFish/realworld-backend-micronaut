
package com.github.al.realworld.domain.model;

import io.micronaut.core.annotation.ReflectiveAccess;
import io.micronaut.core.annotation.TypeHint;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode
@TypeHint
@ReflectiveAccess
@Embeddable
public class FollowRelationId implements Serializable {

    private UUID followerId;
    private UUID followeeId;

}
