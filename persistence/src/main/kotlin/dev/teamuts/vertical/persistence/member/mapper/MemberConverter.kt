package dev.teamuts.vertical.persistence.member.mapper

import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.persistence.member.entity.MemberJpaEntity
import org.springframework.stereotype.Component

@Component
class MemberConverter {
  fun convertToJpaEntity(model: Member): MemberJpaEntity {
    return MemberJpaEntity.of(model)
  }

  fun convertToDomainModel(entity: MemberJpaEntity): Member {
    return Member.fromDatabase(
      id = entity.id,
      userId = entity.userId,
      username = entity.username,
      email = entity.email,
      status = entity.status,
      roleType = entity.roleType,
    )
  }
}
