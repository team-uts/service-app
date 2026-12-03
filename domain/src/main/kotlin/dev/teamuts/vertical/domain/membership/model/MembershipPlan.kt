package dev.teamuts.vertical.domain.membership.model

import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel

@DomainModel
class MembershipPlan
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val displayName: String,
  val code: String,
  val active: Boolean,
  val description: String?,
) : BaseIdentifiableModel<Long>(id, sourceType), MembershipPlanView {
  override val planName: String = displayName
  override val planCode: String = code

  companion object {
    fun fromDatabase(
      id: Long,
      displayName: String,
      code: String,
      active: Boolean,
      description: String?,
    ): MembershipPlan {
      return MembershipPlan(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        displayName = displayName,
        code = code,
        active = active,
        description = description,
      )
    }
  }
}
