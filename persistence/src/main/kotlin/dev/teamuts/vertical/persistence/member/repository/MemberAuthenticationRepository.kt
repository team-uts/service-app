package dev.teamuts.vertical.persistence.member.repository

import dev.teamuts.vertical.persistence.member.entity.MemberAuthenticationJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface MemberAuthenticationRepository : JpaRepository<MemberAuthenticationJpaEntity, Long>
