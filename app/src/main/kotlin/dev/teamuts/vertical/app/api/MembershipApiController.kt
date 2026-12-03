package dev.teamuts.vertical.app.api

import dev.teamuts.shared.http.response.ApiCommonResponse
import dev.teamuts.vertical.domain.membership.dto.MembershipInfo
import dev.teamuts.vertical.domain.membership.usecase.GetMembershipEligibilityUseCase
import java.time.ZonedDateTime
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/membership")
class MembershipApiController(
  private val getMembershipEligibilityUseCase: GetMembershipEligibilityUseCase,
) {
  @GetMapping("/eligibility")
  fun getMembershipEligibility(
    @RequestParam memberId: Long,
    @RequestParam transactedAt: ZonedDateTime,
  ): ApiCommonResponse<MembershipInfo.MembershipEligibility> {
    val result = getMembershipEligibilityUseCase.execute(memberId, transactedAt)

    return ApiCommonResponse.success(result)
  }
}
