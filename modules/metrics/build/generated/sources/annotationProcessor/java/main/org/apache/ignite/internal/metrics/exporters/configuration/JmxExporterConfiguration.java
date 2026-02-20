package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Override;

/**
 * @see JmxExporterConfigurationSchema
 */
public interface JmxExporterConfiguration extends ExporterConfiguration {
    @Override
    JmxExporterConfiguration directProxy();
}
