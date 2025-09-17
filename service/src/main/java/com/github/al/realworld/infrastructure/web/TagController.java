
package com.github.al.realworld.infrastructure.web;

import com.github.al.bus.Bus;
import com.github.al.realworld.api.operation.TagOperations;
import com.github.al.realworld.api.query.GetTags;
import com.github.al.realworld.api.query.GetTagsResult;
import io.micronaut.http.annotation.Controller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Tag(name = "Tags")
@Controller("${api.version}")
public class TagController implements TagOperations {

    private final Bus bus;

    @Override
    public GetTagsResult findAll() {
        return bus.executeQuery(new GetTags());
    }

}
