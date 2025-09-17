
package com.github.al.realworld.api.query;

import com.github.al.realworld.api.dto.CommentDto;
import io.micronaut.core.annotation.ReflectiveAccess;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@ReflectiveAccess
public class GetCommentResult {

    private CommentDto comment;

}
