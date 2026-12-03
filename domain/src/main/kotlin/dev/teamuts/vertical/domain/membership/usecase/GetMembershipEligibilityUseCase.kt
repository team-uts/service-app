package dev.teamuts.vertical.domain.membership.usecase

import dev.teamuts.shared.domain.annotation.UseCase
import dev.teamuts.vertical.domain.member.service.MemberService
import dev.teamuts.vertical.domain.membership.dto.MembershipInfo
import dev.teamuts.vertical.domain.membership.service.MembershipService
import java.time.ZonedDateTime

@UseCase
class GetMembershipEligibilityUseCase(
  private val memberService: MemberService,
  private val membershipService: MembershipService,
) {
  fun execute(memberId: Long, transactedAt: ZonedDateTime): MembershipInfo.MembershipEligibility {
    val member = memberService.getActivatedMember(memberId)

    val membership = membershipService.getMembershipWithPlan(member)

    return MembershipInfo.MembershipEligibility.of(
      member = member,
      membership = membership,
      transactedAt = transactedAt,
    )
  }
}
