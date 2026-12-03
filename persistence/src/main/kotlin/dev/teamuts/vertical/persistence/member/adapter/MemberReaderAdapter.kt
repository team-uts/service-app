package dev.teamuts.vertical.persistence.member.adapter

import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.domain.member.port.persistence.MemberReaderPort
import dev.teamuts.vertical.persistence.member.mapper.MemberConverter
import dev.teamuts.vertical.persistence.member.repository.MemberRepository
import org.springframework.data.repository.findByIdOrNull

@PersistenceAdapter
class MemberReaderAdapter(
  private val memberRepository: MemberRepository,
  private val memberConverter: MemberConverter,
) : MemberReaderPort {
  override fun retrieveById(memberId: Long): Member {
    val entity =
      memberRepository.findByIdOrNull(memberId)
        ?: throw PersistenceException.notFound(Member::class.java, memberId)

    return memberConverter.convertToDomainModel(entity)
  }
}
