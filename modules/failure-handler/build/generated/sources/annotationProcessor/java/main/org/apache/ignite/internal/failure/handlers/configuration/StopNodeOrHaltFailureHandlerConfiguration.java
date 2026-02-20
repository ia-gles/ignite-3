package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.Boolean;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see StopNodeOrHaltFailureHandlerConfigurationSchema
 */
public interface StopNodeOrHaltFailureHandlerConfiguration extends FailureHandlerConfiguration {
    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#tryStop
     */
    ConfigurationValue<Boolean> tryStop();

    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#timeoutMillis
     */
    ConfigurationValue<Long> timeoutMillis();

    @Override
    StopNodeOrHaltFailureHandlerConfiguration directProxy();
}
