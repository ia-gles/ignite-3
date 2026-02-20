package org.apache.ignite.internal.metrics.exporters.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see JmxExporterConfigurationSchema
 */
public interface JmxExporterChange extends JmxExporterView, ExporterChange, PolymorphicChange {
}
