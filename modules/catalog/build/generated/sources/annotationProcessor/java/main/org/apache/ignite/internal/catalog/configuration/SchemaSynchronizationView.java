package org.apache.ignite.internal.catalog.configuration;

/**
 * @see SchemaSynchronizationConfigurationSchema
 */
public interface SchemaSynchronizationView {
    /**
     * @see SchemaSynchronizationConfigurationSchema#delayDurationMillis
     */
    long delayDurationMillis();

    /**
     * @see SchemaSynchronizationConfigurationSchema#maxClockSkewMillis
     */
    long maxClockSkewMillis();
}
