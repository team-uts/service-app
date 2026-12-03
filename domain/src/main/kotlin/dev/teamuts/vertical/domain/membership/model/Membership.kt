package dev.teamuts.vertical.domain.membership.model

import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.utils.AppTimeUtils
import dev.teamuts.vertical.domain.membership.constant.MembershipStatus
import java.time.LocalDateTime
import java.time.ZonedDateTime

@DomainModel
class Membership
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val memberId: Long,
  private val plan: MembershipPlan,
  val status: MembershipStatus,
  val startsAt: LocalDateTime,
  val expiresAt: LocalDateTime,
) : BaseIdentifiableModel<Long>(id, sourceType), MembershipPlanView by plan {
  companion object {
    fun fromDatabase(
      id: Long,
      memberId: Long,
      plan: MembershipPlan,
      status: MembershipStatus,
      startsAt: LocalDateTime,
      expiresAt: LocalDateTime,
    ): Membership {
      return Membership(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        memberId = memberId,
        plan = plan,
        status = status,
        startsAt = startsAt,
        expiresAt = expiresAt,
      )
    }
  }

  fun isEligibleForTransaction(transactedAt: ZonedDateTime): Boolean {
    val transactedAtUtc =
      transactedAt.withZoneSameInstant(AppTimeUtils.GLOBAL_ZONE_OFFSET).toLocalDateTime()

    return plan.active &&
      status == MembershipStatus.ACTIVE &&
      transactedAtUtc.isAfter(startsAt) &&
      transactedAtUtc.isBefore(expiresAt)
  }
}
