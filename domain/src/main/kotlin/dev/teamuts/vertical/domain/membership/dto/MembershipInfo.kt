package dev.teamuts.vertical.domain.membership.dto

import dev.teamuts.shared.auth.constant.RoleType
import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.domain.membership.model.Membership
import java.time.ZonedDateTime

class MembershipInfo {
  data class MembershipEligibility(
    val memberId: Long,
    val roleType: RoleType,
    val planName: String?,
    val code: String?,
    val eligible: Boolean,
  ) {
    companion object {
      fun of(
        member: Member,
        membership: Membership,
        transactedAt: ZonedDateTime,
      ): MembershipEligibility {
        return MembershipEligibility(
          memberId = member.id,
          roleType = member.roleType,
          planName = membership.planName,
          code = membership.planCode,
          eligible = membership.isEligibleForTransaction(transactedAt),
        )
      }
    }
  }
}
