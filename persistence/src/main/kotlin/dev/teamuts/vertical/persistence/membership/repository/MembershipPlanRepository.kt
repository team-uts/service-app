package dev.teamuts.vertical.persistence.membership.repository

import dev.teamuts.vertical.persistence.membership.entity.MembershipPlanJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface MembershipPlanRepository : JpaRepository<MembershipPlanJpaEntity, Long>
