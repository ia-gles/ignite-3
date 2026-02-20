package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;

/**
 * @see LogPushExporterConfigurationSchema
 */
public interface LogPushExporterView extends ExporterView {
    /**
     * @see LogPushExporterConfigurationSchema#periodMillis
     */
    long periodMillis();

    /**
     * @see LogPushExporterConfigurationSchema#oneLinePerMetricSource
     */
    boolean oneLinePerMetricSource();

    /**
     * @see LogPushExporterConfigurationSchema#enabledMetrics
     */
    String[] enabledMetrics();
}
