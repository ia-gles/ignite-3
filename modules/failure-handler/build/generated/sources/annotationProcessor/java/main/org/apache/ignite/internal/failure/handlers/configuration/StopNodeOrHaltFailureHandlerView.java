package org.apache.ignite.internal.failure.handlers.configuration;

/**
 * @see StopNodeOrHaltFailureHandlerConfigurationSchema
 */
public interface StopNodeOrHaltFailureHandlerView extends FailureHandlerView {
    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#tryStop
     */
    boolean tryStop();

    /**
     * @see StopNodeOrHaltFailureHandlerConfigurationSchema#timeoutMillis
     */
    long timeoutMillis();
}
