package dev.teamuts.vertical.domain.member.service

import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.domain.member.port.persistence.MemberReaderPort
import org.springframework.stereotype.Service

@Service
class MemberService(private val memberReaderPort: MemberReaderPort) {
  fun getActivatedMember(memberId: Long): Member {
    return memberReaderPort.retrieveById(memberId).also {
      it.checkActivated()
    }
  }
}
