package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see FailureHandlerConfigurationSchema
 */
public interface FailureHandlerConfiguration extends ConfigurationTree<FailureHandlerView, FailureHandlerChange> {
    /**
     * @see FailureHandlerConfigurationSchema#type
     */
    ConfigurationValue<String> type();

    /**
     * @see FailureHandlerConfigurationSchema#ignoredFailureTypes
     */
    ConfigurationValue<String[]> ignoredFailureTypes();

    @Override
    FailureHandlerConfiguration directProxy();
}
