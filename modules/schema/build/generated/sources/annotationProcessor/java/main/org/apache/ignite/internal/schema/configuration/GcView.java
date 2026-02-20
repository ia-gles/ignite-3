package org.apache.ignite.internal.schema.configuration;

/**
 * @see GcConfigurationSchema
 */
public interface GcView {
    /**
     * @see GcConfigurationSchema#threads
     */
    int threads();

    /**
     * @see GcConfigurationSchema#batchSize
     */
    int batchSize();

    /**
     * @see GcConfigurationSchema#lowWatermark
     */
    LowWatermarkView lowWatermark();
}
