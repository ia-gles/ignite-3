package org.apache.ignite.internal.failure.handlers.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see StopNodeFailureHandlerConfigurationSchema
 */
public interface StopNodeFailureHandlerChange extends StopNodeFailureHandlerView, FailureHandlerChange, PolymorphicChange {
}
