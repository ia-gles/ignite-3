package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see ExporterConfigurationSchema
 */
public interface ExporterChange extends ExporterView {
    <T extends ExporterChange & PolymorphicChange> T convert(Class<T> changeClass);

    ExporterChange convert(String polymorphicTypeId);
}
