package org.apache.ignite.internal.failure.configuration;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.failure.handlers.configuration.FailureHandlerConfiguration;

/**
 * @see FailureProcessorConfigurationSchema
 */
public interface FailureProcessorConfiguration extends ConfigurationTree<FailureProcessorView, FailureProcessorChange> {
    /**
     * @see FailureProcessorConfigurationSchema#oomBufferSizeBytes
     */
    ConfigurationValue<Integer> oomBufferSizeBytes();

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsOnFailure
     */
    ConfigurationValue<Boolean> dumpThreadsOnFailure();

    /**
     * @see FailureProcessorConfigurationSchema#dumpThreadsThrottlingTimeoutMillis
     */
    ConfigurationValue<Long> dumpThreadsThrottlingTimeoutMillis();

    /**
     * @see FailureProcessorConfigurationSchema#handler
     */
    FailureHandlerConfiguration handler();

    @Override
    FailureProcessorConfiguration directProxy();
}
