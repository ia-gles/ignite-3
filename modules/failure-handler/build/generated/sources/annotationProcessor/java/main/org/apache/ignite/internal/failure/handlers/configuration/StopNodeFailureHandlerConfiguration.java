package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.Override;

/**
 * @see StopNodeFailureHandlerConfigurationSchema
 */
public interface StopNodeFailureHandlerConfiguration extends FailureHandlerConfiguration {
    @Override
    StopNodeFailureHandlerConfiguration directProxy();
}
