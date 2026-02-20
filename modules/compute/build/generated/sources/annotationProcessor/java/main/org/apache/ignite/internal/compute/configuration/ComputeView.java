package org.apache.ignite.internal.compute.configuration;

import java.lang.Deprecated;

/**
 * @see ComputeConfigurationSchema
 */
public interface ComputeView {
    /**
     * @see ComputeConfigurationSchema#threadPoolSize
     */
    int threadPoolSize();

    /**
     * @see ComputeConfigurationSchema#threadPoolStopTimeoutMillis
     */
    @Deprecated
    long threadPoolStopTimeoutMillis();

    /**
     * @see ComputeConfigurationSchema#queueMaxSize
     */
    int queueMaxSize();

    /**
     * @see ComputeConfigurationSchema#statesLifetimeMillis
     */
    long statesLifetimeMillis();
}
