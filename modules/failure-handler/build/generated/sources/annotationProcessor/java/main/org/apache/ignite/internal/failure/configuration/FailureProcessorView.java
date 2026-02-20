package org.apache.ignite.internal.failure.configuration;

import org.apache.ignite.internal.failure.handlers.configuration.FailureHandlerView;

/**
 * @see FailureProcessorConfigurationSchema
 */
public interface FailureProcessorView {
    /**
     * @see FailureProcessorConfigurationSchema#oomBufferSizeBytes
     */
    int oomBufferSizeBytes();

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsOnFailure
     */
    boolean dumpThreadsOnFailure();

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsThrottlingTimeoutMillis
     */
    long dumpThreadsThrottlingTimeoutMillis();

    /**
     * @see FailureProcessorConfigurationSchema#handler
     */
    FailureHandlerView handler();
}
