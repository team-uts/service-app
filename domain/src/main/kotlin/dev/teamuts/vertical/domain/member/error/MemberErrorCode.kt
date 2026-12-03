package dev.teamuts.vertical.domain.member.error

import dev.teamuts.shared.error.constant.KtErrorCode
import org.springframework.http.HttpStatus

enum class MemberErrorCode(
  override val code: String,
  override val httpStatus: HttpStatus,
) : KtErrorCode {
  NOT_ACTIVE_MEMBER("MEM-0001", HttpStatus.FORBIDDEN);

  override val messageKey: String = "member.$name"
}
