package dev.teamuts.vertical.persistence.membership.repository.custom

import com.querydsl.jpa.impl.JPAQueryFactory
import dev.teamuts.vertical.persistence.common.constant.JpaConstants.APP_JPA_QUERY_FACTORY
import dev.teamuts.vertical.persistence.membership.entity.MembershipJpaEntity
import dev.teamuts.vertical.persistence.membership.entity.QMembershipJpaEntity.membershipJpaEntity
import org.springframework.beans.factory.annotation.Qualifier

class MembershipQueryRepositoryImpl(
  @Qualifier(APP_JPA_QUERY_FACTORY) private val jpaQueryFactory: JPAQueryFactory,
) : MembershipQueryRepository {
  override fun findByMemberIdJoiningPlan(memberId: Long): MembershipJpaEntity? {
    return jpaQueryFactory
      .selectFrom(membershipJpaEntity)
      .innerJoin(membershipJpaEntity.plan)
      .fetchJoin()
      .where(membershipJpaEntity.memberId.eq(memberId))
      .fetchFirst()
  }
}
