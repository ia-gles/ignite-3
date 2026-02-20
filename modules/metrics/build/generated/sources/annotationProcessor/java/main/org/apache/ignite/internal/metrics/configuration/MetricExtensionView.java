package org.apache.ignite.internal.metrics.configuration;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see MetricExtensionConfigurationSchema
 */
public interface MetricExtensionView extends ClusterView {
    /**
     * @see MetricExtensionConfigurationSchema#metrics
     */
    MetricView metrics();
}
