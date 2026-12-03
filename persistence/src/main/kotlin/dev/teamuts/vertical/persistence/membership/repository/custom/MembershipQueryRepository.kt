package dev.teamuts.vertical.persistence.membership.repository.custom

import dev.teamuts.vertical.persistence.membership.entity.MembershipJpaEntity

interface MembershipQueryRepository {
  fun findByMemberIdJoiningPlan(memberId: Long): MembershipJpaEntity?
}
