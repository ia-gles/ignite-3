package org.apache.ignite.internal.metrics.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see MetricExtensionConfigurationSchema
 */
public interface MetricExtensionChange extends MetricExtensionView, ClusterChange {
    /**
     * @see MetricExtensionConfigurationSchema#metrics
     */
    MetricChange changeMetrics();

    /**
     * @see MetricExtensionConfigurationSchema#metrics
     */
    MetricExtensionChange changeMetrics(Consumer<MetricChange> metrics);
}
