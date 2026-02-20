package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.Override;

/**
 * @see NoOpFailureHandlerConfigurationSchema
 */
public interface NoOpFailureHandlerConfiguration extends FailureHandlerConfiguration {
    @Override
    NoOpFailureHandlerConfiguration directProxy();
}
