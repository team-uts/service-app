package dev.teamuts.vertical.persistence.membership.adapter

import dev.teamuts.shared.data.PersistenceErrorCode
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import dev.teamuts.vertical.domain.membership.model.Membership
import dev.teamuts.vertical.domain.membership.port.persistence.MembershipReaderPort
import dev.teamuts.vertical.persistence.membership.mapper.MembershipConverter
import dev.teamuts.vertical.persistence.membership.mapper.MembershipPlanConverter
import dev.teamuts.vertical.persistence.membership.repository.MembershipRepository

@PersistenceAdapter
class MembershipReaderAdapter(
  private val membershipRepository: MembershipRepository,
  private val membershipConverter: MembershipConverter,
  private val membershipPlanConverter: MembershipPlanConverter,
) : MembershipReaderPort {
  override fun retrieveByMemberIdWithPlan(memberId: Long): Membership {
    val entity =
      membershipRepository.findByMemberIdJoiningPlan(memberId)
        ?: throw PersistenceException.of(
          PersistenceErrorCode.NOT_FOUND,
          "Membership with plan not found for member ID $memberId",
        )

    val plan = membershipPlanConverter.convertToDomainModel(entity.plan)

    return membershipConverter.convertToDomainModel(entity, plan)
  }
}
