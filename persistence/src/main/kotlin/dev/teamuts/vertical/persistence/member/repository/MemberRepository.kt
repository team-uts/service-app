package dev.teamuts.vertical.persistence.member.repository

import dev.teamuts.vertical.domain.member.constant.MemberStatus
import dev.teamuts.vertical.persistence.member.entity.MemberJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface MemberRepository : JpaRepository<MemberJpaEntity, Long> {
  fun findByIdAndStatus(id: Long, status: MemberStatus): MemberJpaEntity?
}
