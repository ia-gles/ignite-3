package org.apache.ignite.internal.metrics.configuration;

import org.apache.ignite.configuration.NamedListView;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterView;

/**
 * @see MetricConfigurationSchema
 */
public interface MetricView {
    /**
     * @see MetricConfigurationSchema#exporters
     */
    NamedListView<? extends ExporterView> exporters();
}
