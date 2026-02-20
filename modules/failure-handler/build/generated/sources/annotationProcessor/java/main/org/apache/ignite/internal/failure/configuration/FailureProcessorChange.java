package org.apache.ignite.internal.failure.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.failure.handlers.configuration.FailureHandlerChange;

/**
 * @see FailureProcessorConfigurationSchema
 */
public interface FailureProcessorChange extends FailureProcessorView {
    /**
     * @see FailureProcessorConfigurationSchema#oomBufferSizeBytes
     */
    FailureProcessorChange changeOomBufferSizeBytes(int oomBufferSizeBytes);

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsOnFailure
     */
    FailureProcessorChange changeDumpThreadsOnFailure(boolean dumpThreadsOnFailure);

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsThrottlingTimeoutMillis
     */
    FailureProcessorChange changeDumpThreadsThrottlingTimeoutMillis(
            long dumpThreadsThrottlingTimeoutMillis);

    /**
     * @see FailureProcessorConfigurationSchema#handler
     */
    FailureHandlerChange changeHandler();

    /**
     * @see FailureProcessorConfigurationSchema#handler
     */
    FailureProcessorChange changeHandler(Consumer<FailureHandlerChange> handler);
}
