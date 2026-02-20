package org.apache.ignite.internal.metrics.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.NamedConfigurationTree;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterChange;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterConfiguration;
import org.apache.ignite.internal.metrics.exporters.configuration.ExporterView;

/**
 * @see MetricConfigurationSchema
 */
public interface MetricConfiguration extends ConfigurationTree<MetricView, MetricChange> {
    /**
     * @see MetricConfigurationSchema#exporters
     */
    NamedConfigurationTree<ExporterConfiguration, ExporterView, ExporterChange> exporters();

    @Override
    MetricConfiguration directProxy();
}
