
package com.github.al.realworld.infrastructure.config;

import io.micronaut.core.annotation.TypeHint;

@TypeHint(
        typeNames = {
                "ch.qos.logback.classic.jul.LevelChangePropagator",
                "java.util.UUID",
                "io.jsonwebtoken.impl.DefaultJwtBuilder",
                "io.jsonwebtoken.impl.DefaultJwtParserBuilder"
        },
        accessType = {
                TypeHint.AccessType.ALL_DECLARED_CONSTRUCTORS,
                TypeHint.AccessType.ALL_DECLARED_FIELDS,
                TypeHint.AccessType.ALL_PUBLIC_METHODS
        }
)
public class GraalConfig {
}
