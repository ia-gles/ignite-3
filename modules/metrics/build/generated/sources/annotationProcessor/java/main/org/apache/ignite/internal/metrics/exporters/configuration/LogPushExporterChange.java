package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see LogPushExporterConfigurationSchema
 */
public interface LogPushExporterChange extends LogPushExporterView, ExporterChange, PolymorphicChange {
    /**
     * @see LogPushExporterConfigurationSchema#periodMillis
     */
    LogPushExporterChange changePeriodMillis(long periodMillis);

    /**
     * @see LogPushExporterConfigurationSchema#oneLinePerMetricSource
     */
    LogPushExporterChange changeOneLinePerMetricSource(boolean oneLinePerMetricSource);

    /**
     * @see LogPushExporterConfigurationSchema#enabledMetrics
     */
    LogPushExporterChange changeEnabledMetrics(String... enabledMetrics);
}
