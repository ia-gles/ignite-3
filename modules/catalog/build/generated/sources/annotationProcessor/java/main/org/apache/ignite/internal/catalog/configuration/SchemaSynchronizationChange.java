package org.apache.ignite.internal.catalog.configuration;

/**
 * @see SchemaSynchronizationConfigurationSchema
 */
public interface SchemaSynchronizationChange extends SchemaSynchronizationView {
    /**
     * @see SchemaSynchronizationConfigurationSchema#delayDurationMillis
     */
    SchemaSynchronizationChange changeDelayDurationMillis(long delayDurationMillis);

    /**
     * @see SchemaSynchronizationConfigurationSchema#maxClockSkewMillis
     */
    SchemaSynchronizationChange changeMaxClockSkewMillis(long maxClockSkewMillis);
}
