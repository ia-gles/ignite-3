package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;

/**
 * @see ExporterConfigurationSchema
 */
public interface ExporterView {
    /**
     * @see ExporterConfigurationSchema#exporterName
     */
    String exporterName();

    /**
     * @see ExporterConfigurationSchema#name
     */
    String name();
}
