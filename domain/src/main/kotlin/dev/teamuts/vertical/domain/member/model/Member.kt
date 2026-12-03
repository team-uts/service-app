package dev.teamuts.vertical.domain.member.model

import dev.teamuts.shared.auth.constant.RoleType
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.vertical.domain.member.constant.MemberStatus
import dev.teamuts.vertical.domain.member.error.MemberErrorCode
import dev.teamuts.vertical.domain.member.error.MemberException

@DomainModel
class Member
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val userId: String,
  val username: String,
  val email: String?,
  val status: MemberStatus,
  val roleType: RoleType,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
    fun fromDatabase(
      id: Long,
      userId: String,
      username: String,
      email: String?,
      status: MemberStatus,
      roleType: RoleType,
    ): Member {
      return Member(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        userId = userId,
        username = username,
        email = email,
        status = status,
        roleType = roleType,
      )
    }
  }

  fun checkActivated() {
    check(status == MemberStatus.ACTIVATED) {
      throw MemberException.of(MemberErrorCode.NOT_ACTIVE_MEMBER, status)
    }
  }
}
