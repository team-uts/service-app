package dev.teamuts.vertical.domain.member.error

import dev.teamuts.shared.error.exception.BusinessException
import dev.teamuts.shared.error.exception.ErrorArguments

class MemberException private constructor(errorCode: MemberErrorCode, vararg args: Any?) :
  BusinessException(errorCode, ErrorArguments.of(*args)) {
  companion object {
    fun of(errorCode: MemberErrorCode, vararg args: Any?): MemberException {
      return MemberException(errorCode, *args)
    }
  }
}
