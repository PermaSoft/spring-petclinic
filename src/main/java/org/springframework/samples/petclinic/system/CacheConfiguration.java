/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.system;

import org.springframework.boot.cache.autoconfigure.JCacheManagerCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.configuration.MutableConfiguration;

/**
 * JCache (JSR-107) configuration for application caching.
 * <p>
 * Implements caching support for the veterinarian directory (BR-VET-03). Uses Caffeine as
 * the JCache provider (configured via dependencies).
 * </p>
 *
 * <h2>Cache Regions</h2>
 * <ul>
 * <li><b>vets:</b> Caches {@link org.springframework.samples.petclinic.vet.Vet}
 * queries</li>
 * </ul>
 *
 * <h2>Monitoring</h2> Statistics are enabled for JMX access, allowing cache hit/miss
 * monitoring via tools like JConsole or VisualVM.
 *
 * @see org.springframework.samples.petclinic.vet.VetRepository
 * @see <a href="https://docs.spring.io/spring-boot/reference/io/caching.html">Spring Boot
 * Caching</a>
 * @see <a href="https://github.com/ben-manes/caffeine">Caffeine Cache</a>
 */
@Configuration(proxyBeanMethods = false)
@EnableCaching
class CacheConfiguration {

	/**
	 * Creates the "vets" cache region for veterinarian data.
	 * <p>
	 * <b>BR-VET-03:</b> Caches vet queries to reduce database load. Vet data is read-only
	 * reference data, ideal for caching.
	 * </p>
	 * @return customizer that creates the vets cache
	 */
	@Bean
	public JCacheManagerCustomizer petclinicCacheConfigurationCustomizer() {
		return cm -> cm.createCache("vets", cacheConfiguration());
	}

	/**
	 * Create a simple configuration that enable statistics via the JCache programmatic
	 * configuration API.
	 * <p>
	 * Within the configuration object that is provided by the JCache API standard, there
	 * is only a very limited set of configuration options. The really relevant
	 * configuration options (like the size limit) must be set via a configuration
	 * mechanism that is provided by the selected JCache implementation.
	 */
	private javax.cache.configuration.Configuration<Object, Object> cacheConfiguration() {
		return new MutableConfiguration<>().setStatisticsEnabled(true);
	}

}
