package org.apache.ignite.internal.schema.configuration;

/**
 * @see LowWatermarkConfigurationSchema
 */
public interface LowWatermarkChange extends LowWatermarkView {
    /**
     * @see LowWatermarkConfigurationSchema#dataAvailabilityTimeMillis
     */
    LowWatermarkChange changeDataAvailabilityTimeMillis(long dataAvailabilityTimeMillis);

    /**
     * @see LowWatermarkConfigurationSchema#updateIntervalMillis
     */
    LowWatermarkChange changeUpdateIntervalMillis(long updateIntervalMillis);
}
