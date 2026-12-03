package dev.teamuts.vertical.persistence.membership.entity

import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_INDEX
import dev.teamuts.vertical.domain.membership.constant.MembershipStatus
import dev.teamuts.vertical.domain.membership.model.Membership
import dev.teamuts.vertical.persistence.common.entity.entity.BaseAuditableEntity
import jakarta.persistence.*
import java.time.LocalDateTime

private const val TABLE_ABBR = "mship"

@Entity
@Table(
  catalog = "vertical",
  name = "memberships",
  indexes =
    [
      Index(
        name = "${PREFIX_INDEX}_${TABLE_ABBR}_memberid",
        columnList = "member_id",
      ),
      Index(
        name = "${PREFIX_INDEX}_${TABLE_ABBR}_planid",
        columnList = "plan_id",
      ),
    ],
)
class MembershipJpaEntity
protected constructor(
  memberId: Long,
  plan: MembershipPlanJpaEntity,
  status: MembershipStatus,
  startsAt: LocalDateTime,
  expiresAt: LocalDateTime,
) : BaseAuditableEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false, columnDefinition = "BIGINT UNSIGNED")
  var id: Long = 0L
    protected set

  @Column(
    name = "member_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "member ID",
  )
  var memberId: Long = memberId
    protected set

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(
    name = "plan_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "membership plan ID",
  )
  var plan: MembershipPlanJpaEntity = plan
    protected set

  @Enumerated(EnumType.STRING)
  @Column(
    name = "status",
    nullable = false,
    length = 32,
    comment = "membership status",
  )
  var status: MembershipStatus = status
    protected set

  @Column(
    name = "starts_at",
    nullable = false,
    columnDefinition = "DATETIME",
    comment = "membership start date in UTC",
  )
  var startsAt: LocalDateTime = startsAt
    protected set

  @Column(
    name = "expires_at",
    nullable = false,
    columnDefinition = "DATETIME",
    comment = "membership expiration date in UTC",
  )
  var expiresAt: LocalDateTime = expiresAt
    protected set

  companion object {
    fun of(model: Membership, plan: MembershipPlanJpaEntity): MembershipJpaEntity =
      MembershipJpaEntity(
        memberId = model.memberId,
        plan = plan,
        status = model.status,
        startsAt = model.startsAt,
        expiresAt = model.expiresAt,
      )
  }
}
