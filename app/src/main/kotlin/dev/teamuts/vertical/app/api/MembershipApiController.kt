package dev.teamuts.vertical.app.api

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/membership")
class MembershipApiController {
  @GetMapping("/status")
  fun getMembershipStatus(): String {
    return "Membership API is running"
  }
}
