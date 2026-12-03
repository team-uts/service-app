package dev.teamuts.vertical.persistence.membership.mapper

import dev.teamuts.vertical.domain.membership.model.Membership
import dev.teamuts.vertical.domain.membership.model.MembershipPlan
import dev.teamuts.vertical.persistence.membership.entity.MembershipJpaEntity
import dev.teamuts.vertical.persistence.membership.entity.MembershipPlanJpaEntity
import org.springframework.stereotype.Component

@Component
class MembershipConverter {
  fun convertToJpaEntity(model: Membership, plan: MembershipPlanJpaEntity): MembershipJpaEntity {
    return MembershipJpaEntity.of(model, plan)
  }

  fun convertToDomainModel(entity: MembershipJpaEntity, plan: MembershipPlan): Membership {
    return Membership.fromDatabase(
      id = entity.id,
      memberId = entity.memberId,
      plan = plan,
      status = entity.status,
      startsAt = entity.startsAt,
      expiresAt = entity.expiresAt,
    )
  }
}
