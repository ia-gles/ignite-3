package org.apache.ignite.internal.schema.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see GcConfigurationSchema
 */
public interface GcConfiguration extends ConfigurationTree<GcView, GcChange> {
    /**
     * @see GcConfigurationSchema#threads
     */
    ConfigurationValue<Integer> threads();

    /**
     * @see GcConfigurationSchema#batchSize
     */
    ConfigurationValue<Integer> batchSize();

    /**
     * @see GcConfigurationSchema#lowWatermark
     */
    LowWatermarkConfiguration lowWatermark();

    @Override
    GcConfiguration directProxy();
}
