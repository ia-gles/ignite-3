package org.apache.ignite.internal.failure.handlers.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see StopNodeOrHaltFailureHandlerConfigurationSchema
 */
public interface StopNodeOrHaltFailureHandlerChange extends StopNodeOrHaltFailureHandlerView, FailureHandlerChange, PolymorphicChange {
    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#tryStop
     */
    StopNodeOrHaltFailureHandlerChange changeTryStop(boolean tryStop);

    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#timeoutMillis
     */
    StopNodeOrHaltFailureHandlerChange changeTimeoutMillis(long timeoutMillis);
}
