package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Boolean;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see LogPushExporterConfigurationSchema
 */
public interface LogPushExporterConfiguration extends ExporterConfiguration {
    /**
     * @see LogPushExporterConfigurationSchema#periodMillis
     */
    ConfigurationValue<Long> periodMillis();

    /**
     * @see LogPushExporterConfigurationSchema#oneLinePerMetricSource
     */
    ConfigurationValue<Boolean> oneLinePerMetricSource();

    /**
     * @see LogPushExporterConfigurationSchema#enabledMetrics
     */
    ConfigurationValue<String[]> enabledMetrics();

    @Override
    LogPushExporterConfiguration directProxy();
}
