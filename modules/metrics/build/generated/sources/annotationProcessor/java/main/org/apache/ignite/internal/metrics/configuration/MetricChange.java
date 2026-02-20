package org.apache.ignite.internal.metrics.configuration;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterChange;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterView;

/**
 * @see MetricConfigurationSchema
 */
public interface MetricChange extends MetricView {
    /**
     * @see MetricConfigurationSchema#exporters
     */
    NamedListChange<ExporterView, ExporterChange> changeExporters();

    /**
     * @see MetricConfigurationSchema#exporters
     */
    MetricChange changeExporters(Consumer<NamedListChange<ExporterView, ExporterChange>> exporters);
}
