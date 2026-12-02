package dev.teamuts.vertical.persistence.common.config

import com.querydsl.jpa.impl.JPAQueryFactory
import dev.teamuts.shared.data.constant.TransactionConstants.APP_TRANSACTION_MANAGER
import dev.teamuts.shared.utils.AppTimeUtils
import dev.teamuts.vertical.persistence.common.constant.DataSourceConstants.APPLICATION_DATA_SOURCE
import dev.teamuts.vertical.persistence.common.constant.JpaConstants.APP_ENTITY_MANAGER
import dev.teamuts.vertical.persistence.common.constant.JpaConstants.APP_JPA_QUERY_FACTORY
import jakarta.persistence.EntityManager
import java.util.*
import javax.sql.DataSource
import org.hibernate.cfg.SchemaToolingSettings
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.hibernate.autoconfigure.HibernateProperties
import org.springframework.boot.jpa.autoconfigure.JpaProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.data.auditing.DateTimeProvider
import org.springframework.data.domain.AuditorAware
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter

@Configuration(proxyBeanMethods = false)
@EnableJpaAuditing(
  auditorAwareRef = "auditorProvider",
  dateTimeProviderRef = "auditingDateTimeProvider",
)
@EnableJpaRepositories(
  basePackages = ["dev.teamuts.vertical.persistence.**.repository"],
  entityManagerFactoryRef = APP_ENTITY_MANAGER,
  transactionManagerRef = APP_TRANSACTION_MANAGER,
)
class JpaConfig(
  private val jpaProperties: JpaProperties,
  private val hibernateProperties: HibernateProperties,
) {
  companion object {
    const val SYSTEM = "system"
  }

  @Primary
  @Bean(APP_ENTITY_MANAGER)
  fun appEntityManager(
    @Qualifier(APPLICATION_DATA_SOURCE) applicationDataSource: DataSource,
  ): LocalContainerEntityManagerFactoryBean {
    val mergedJpaProperties =
      Properties().apply {
        this.putAll(jpaProperties.properties)
        this[SchemaToolingSettings.HBM2DDL_AUTO] = hibernateProperties.ddlAuto
      }

    return LocalContainerEntityManagerFactoryBean().apply {
      this.jpaVendorAdapter = HibernateJpaVendorAdapter()
      this.setJpaProperties(mergedJpaProperties)
      this.dataSource = applicationDataSource
      this.persistenceUnitName = "verticalApp"
      this.setPackagesToScan("dev.teamuts.vertical.persistence.*.entity")
    }
  }

  @Bean(APP_JPA_QUERY_FACTORY)
  fun jpaQueryFactory(
    @Qualifier(APP_ENTITY_MANAGER) appEntityManager: EntityManager,
  ): JPAQueryFactory {
    return JPAQueryFactory(appEntityManager)
  }

  @Bean
  fun auditorProvider(): AuditorAware<String> = AuditorAware {
    Optional.of(SYSTEM)
  }

  @Bean
  fun auditingDateTimeProvider(): DateTimeProvider = DateTimeProvider {
    Optional.of(AppTimeUtils.getNowTime())
  }
}
