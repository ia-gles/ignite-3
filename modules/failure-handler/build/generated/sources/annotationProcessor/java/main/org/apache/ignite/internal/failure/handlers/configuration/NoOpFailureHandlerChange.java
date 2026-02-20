package org.apache.ignite.internal.failure.handlers.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see NoOpFailureHandlerConfigurationSchema
 */
public interface NoOpFailureHandlerChange extends NoOpFailureHandlerView, FailureHandlerChange, PolymorphicChange {
}
