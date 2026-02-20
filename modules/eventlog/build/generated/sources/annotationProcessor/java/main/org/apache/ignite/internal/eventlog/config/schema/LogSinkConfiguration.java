package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see LogSinkConfigurationSchema
 */
public interface LogSinkConfiguration extends SinkConfiguration {
    /**
     * @see LogSinkConfigurationSchema#criteria
     */
    ConfigurationValue<String> criteria();

    /**
     * @see LogSinkConfigurationSchema#level
     */
    ConfigurationValue<String> level();

    /**
     * @see LogSinkConfigurationSchema#format
     */
    ConfigurationValue<String> format();

    @Override
    LogSinkConfiguration directProxy();
}
