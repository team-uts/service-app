package dev.teamuts.vertical.persistence.membership.repository

import dev.teamuts.vertical.persistence.membership.entity.MembershipJpaEntity
import dev.teamuts.vertical.persistence.membership.repository.custom.MembershipQueryRepository
import org.springframework.data.jpa.repository.JpaRepository

interface MembershipRepository : JpaRepository<MembershipJpaEntity, Long>, MembershipQueryRepository
