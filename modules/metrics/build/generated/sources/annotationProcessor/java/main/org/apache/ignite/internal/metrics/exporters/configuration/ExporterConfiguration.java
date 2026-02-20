package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ExporterConfigurationSchema
 */
public interface ExporterConfiguration extends ConfigurationTree<ExporterView, ExporterChange> {
    /**
     * @see ExporterConfigurationSchema#exporterName
     */
    ConfigurationValue<String> exporterName();

    /**
     * @see ExporterConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    @Override
    ExporterConfiguration directProxy();
}
