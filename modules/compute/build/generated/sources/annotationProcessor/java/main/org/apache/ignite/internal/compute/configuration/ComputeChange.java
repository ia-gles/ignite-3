package org.apache.ignite.internal.compute.configuration;

import java.lang.Deprecated;

/**
 * @see ComputeConfigurationSchema
 */
public interface ComputeChange extends ComputeView {
    /**
     * @see ComputeConfigurationSchema#threadPoolSize
     */
    ComputeChange changeThreadPoolSize(int threadPoolSize);

    /**
     * @see ComputeConfigurationSchema#threadPoolStopTimeoutMillis
     */
    @Deprecated
    ComputeChange changeThreadPoolStopTimeoutMillis(long threadPoolStopTimeoutMillis);

    /**
     * @see ComputeConfigurationSchema#queueMaxSize
     */
    ComputeChange changeQueueMaxSize(int queueMaxSize);

    /**
     * @see ComputeConfigurationSchema#statesLifetimeMillis
     */
    ComputeChange changeStatesLifetimeMillis(long statesLifetimeMillis);
}
