package dev.teamuts.vertical.persistence.membership.entity

import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_UNIQUE
import dev.teamuts.vertical.domain.membership.model.MembershipPlan
import dev.teamuts.vertical.persistence.common.entity.entity.BaseAuditableEntity
import jakarta.persistence.*

private const val TABLE_ABBR = "mshipp"

@Entity
@Table(
  catalog = "vertical",
  name = "membership_plans",
  uniqueConstraints =
    [
      UniqueConstraint(
        name = "${PREFIX_UNIQUE}_${TABLE_ABBR}_code",
        columnNames = ["code"],
      ),
    ],
)
class MembershipPlanJpaEntity
protected constructor(
  displayName: String,
  code: String,
  active: Boolean,
  description: String?,
) : BaseAuditableEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false, columnDefinition = "BIGINT UNSIGNED")
  var id: Long = 0L
    protected set

  @Column(
    name = "display_name",
    nullable = false,
    length = 100,
    comment = "membership plan display name",
  )
  var displayName: String = displayName
    protected set

  @Column(name = "code", nullable = false, length = 50, comment = "membership plan code")
  var code: String = code
    protected set

  @Column(name = "is_active", nullable = false, comment = "is active (true, false)")
  var active: Boolean = active
    protected set

  @Column(name = "description", length = 500, comment = "membership plan description")
  var description: String? = description
    protected set

  companion object {
    fun of(model: MembershipPlan): MembershipPlanJpaEntity =
      MembershipPlanJpaEntity(
        displayName = model.planName,
        code = model.planCode,
        active = model.active,
        description = model.description,
      )
  }
}
