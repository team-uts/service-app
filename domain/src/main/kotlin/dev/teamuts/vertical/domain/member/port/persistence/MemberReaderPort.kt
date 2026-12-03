package dev.teamuts.vertical.domain.member.port.persistence

import dev.teamuts.vertical.domain.member.model.Member

interface MemberReaderPort {
  fun retrieveById(memberId: Long): Member
}
