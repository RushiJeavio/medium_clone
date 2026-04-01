package io.spring.api;

import io.spring.infrastructure.mybatis.readservice.UserRelationshipQueryService;
import java.util.HashMap;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/follows")
@AllArgsConstructor
public class FollowsApi {
  private UserRelationshipQueryService userRelationshipQueryService;

  @GetMapping
  public ResponseEntity getAllFollows() {
    return ResponseEntity.ok(
        new HashMap<String, Object>() {
          {
            put("follows", userRelationshipQueryService.findAllFollows());
          }
        });
  }
}
