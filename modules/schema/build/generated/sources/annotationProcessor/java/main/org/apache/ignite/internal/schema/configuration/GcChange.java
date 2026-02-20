package org.apache.ignite.internal.schema.configuration;

import java.util.function.Consumer;

/**
 * @see GcConfigurationSchema
 */
public interface GcChange extends GcView {
    /**
     * @see GcConfigurationSchema#threads
     */
    GcChange changeThreads(int threads);

    /**
     * @see GcConfigurationSchema#batchSize
     */
    GcChange changeBatchSize(int batchSize);

    /**
     * @see GcConfigurationSchema#lowWatermark
     */
    LowWatermarkChange changeLowWatermark();

    /**
     * @see GcConfigurationSchema#lowWatermark
     */
    GcChange changeLowWatermark(Consumer<LowWatermarkChange> lowWatermark);
}
