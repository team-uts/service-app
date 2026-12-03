package dev.teamuts.vertical.persistence.common.entity.entity

import jakarta.persistence.Column
import jakarta.persistence.EntityListeners
import jakarta.persistence.MappedSuperclass
import java.time.ZonedDateTime
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
abstract class BaseAuditableEntity : BaseCreationEntity() {
  @LastModifiedDate
  @Column(name = "updated_at")
  lateinit var updatedAt: ZonedDateTime
    protected set

  @LastModifiedBy
  @Column(name = "updated_by", comment = "updater")
  lateinit var updatedBy: String
    protected set
}
