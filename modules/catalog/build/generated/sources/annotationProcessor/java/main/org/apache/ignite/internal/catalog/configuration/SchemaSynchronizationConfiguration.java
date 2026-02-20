package org.apache.ignite.internal.catalog.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SchemaSynchronizationConfigurationSchema
 */
public interface SchemaSynchronizationConfiguration extends ConfigurationTree<SchemaSynchronizationView, SchemaSynchronizationChange> {
    /**
     * @see SchemaSynchronizationConfigurationSchema#delayDurationMillis
     */
    ConfigurationValue<Long> delayDurationMillis();

    /**
     * @see SchemaSynchronizationConfigurationSchema#maxClockSkewMillis
     */
    ConfigurationValue<Long> maxClockSkewMillis();

    @Override
    SchemaSynchronizationConfiguration directProxy();
}
