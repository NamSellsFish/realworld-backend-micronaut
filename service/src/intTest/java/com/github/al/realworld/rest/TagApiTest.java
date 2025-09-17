
package com.github.al.realworld.rest;

import com.github.al.realworld.api.operation.TagClient;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@MicronautTest
public class TagApiTest {

    @Inject
    private TagClient tagClient;

    @Test
    void test() {
        tagClient.findAll();
    }

}
