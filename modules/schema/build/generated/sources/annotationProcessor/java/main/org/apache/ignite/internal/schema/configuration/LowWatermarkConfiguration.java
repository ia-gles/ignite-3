package org.apache.ignite.internal.schema.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see LowWatermarkConfigurationSchema
 */
public interface LowWatermarkConfiguration extends ConfigurationTree<LowWatermarkView, LowWatermarkChange> {
    /**
     * @see LowWatermarkConfigurationSchema#dataAvailabilityTimeMillis
     */
    ConfigurationValue<Long> dataAvailabilityTimeMillis();

    /**
     * @see LowWatermarkConfigurationSchema#updateIntervalMillis
     */
    ConfigurationValue<Long> updateIntervalMillis();

    @Override
    LowWatermarkConfiguration directProxy();
}
