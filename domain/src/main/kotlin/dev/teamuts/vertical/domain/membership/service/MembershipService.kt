package dev.teamuts.vertical.domain.membership.service

import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.domain.membership.model.Membership
import dev.teamuts.vertical.domain.membership.port.persistence.MembershipReaderPort
import org.springframework.stereotype.Service

@Service
class MembershipService(private val membershipReaderPort: MembershipReaderPort) {
  fun getMembershipWithPlan(member: Member): Membership {
    return membershipReaderPort.retrieveByMemberIdWithPlan(member.id)
  }
}
