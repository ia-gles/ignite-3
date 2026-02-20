package org.apache.ignite.internal.schema.configuration;

/**
 * @see LowWatermarkConfigurationSchema
 */
public interface LowWatermarkView {
    /**
     * @see LowWatermarkConfigurationSchema#dataAvailabilityTimeMillis
     */
    long dataAvailabilityTimeMillis();

    /**
     * @see LowWatermarkConfigurationSchema#updateIntervalMillis
     */
    long updateIntervalMillis();
}
