package dev.teamuts.vertical.persistence.membership.mapper

import dev.teamuts.vertical.domain.membership.model.MembershipPlan
import dev.teamuts.vertical.persistence.membership.entity.MembershipPlanJpaEntity
import org.springframework.stereotype.Component

@Component
class MembershipPlanConverter {
  fun convertToJpaEntity(model: MembershipPlan): MembershipPlanJpaEntity {
    return MembershipPlanJpaEntity.of(model)
  }

  fun convertToDomainModel(entity: MembershipPlanJpaEntity): MembershipPlan {
    return MembershipPlan.fromDatabase(
      id = entity.id,
      displayName = entity.displayName,
      code = entity.code,
      active = entity.active,
      description = entity.description,
    )
  }
}
