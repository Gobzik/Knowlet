package com.knowlet.config

import org.springframework.cache.annotation.EnableCaching
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.transaction.annotation.EnableTransactionManagement

/**
 * Database configuration
 * Enables JPA repositories, auditing, caching, and transaction management
 */
@Configuration
@EnableJpaRepositories(basePackages = ["com.knowlet.infrastructure.persistence.repository"])
@EnableJpaAuditing
@EnableCaching
@EnableTransactionManagement
class DatabaseConfig
