package dev.teamuts.vertical.persistence.member.entity

import dev.teamuts.shared.auth.constant.RoleType
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_INDEX
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_UNIQUE
import dev.teamuts.vertical.domain.member.constant.MemberStatus
import dev.teamuts.vertical.domain.member.model.Member
import dev.teamuts.vertical.persistence.common.entity.entity.BaseAuditableEntity
import jakarta.persistence.*

private const val TABLE_ABBR = "m"

@Entity
@Table(
  catalog = "vertical",
  name = "members",
  uniqueConstraints =
    [
      UniqueConstraint(
        name = "${PREFIX_UNIQUE}_${TABLE_ABBR}_userid",
        columnNames = ["user_id"],
      ),
    ],
  indexes =
    [
      Index(
        name = "${PREFIX_INDEX}_${TABLE_ABBR}_email",
        columnList = "email",
      ),
    ],
)
class MemberJpaEntity
protected constructor(
  userId: String,
  username: String,
  email: String?,
  status: MemberStatus,
  roleType: RoleType,
) : BaseAuditableEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  var id: Long = 0L
    protected set

  @Column(name = "user_id", nullable = false, length = 40, comment = "member unique user ID")
  var userId: String = userId
    protected set

  @Column(name = "username", nullable = false, length = 40, comment = "member username(nickname)")
  var username: String = username
    protected set

  @Column(name = "email", length = 254, comment = "member email")
  var email: String? = email
    protected set

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, length = 32, comment = "member status")
  var status: MemberStatus = status
    protected set

  @Enumerated(EnumType.STRING)
  @Column(name = "role_type", nullable = false, length = 32, comment = "member role")
  var roleType: RoleType = roleType
    protected set

  companion object {
    fun of(model: Member): MemberJpaEntity =
      MemberJpaEntity(
        userId = model.userId,
        username = model.username,
        email = model.email,
        status = model.status,
        roleType = model.roleType,
      )
  }
}
