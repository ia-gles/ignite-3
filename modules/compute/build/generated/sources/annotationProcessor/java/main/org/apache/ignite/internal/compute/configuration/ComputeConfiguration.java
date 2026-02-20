package org.apache.ignite.internal.compute.configuration;

import java.lang.Deprecated;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ComputeConfigurationSchema
 */
public interface ComputeConfiguration extends ConfigurationTree<ComputeView, ComputeChange> {
    /**
     * @see ComputeConfigurationSchema#threadPoolSize
     */
    ConfigurationValue<Integer> threadPoolSize();

    /**
     * @see ComputeConfigurationSchema#threadPoolStopTimeoutMillis
     */
    @Deprecated
    ConfigurationValue<Long> threadPoolStopTimeoutMillis();

    /**
     * @see ComputeConfigurationSchema#queueMaxSize
     */
    ConfigurationValue<Integer> queueMaxSize();

    /**
     * @see ComputeConfigurationSchema#statesLifetimeMillis
     */
    ConfigurationValue<Long> statesLifetimeMillis();

    @Override
    ComputeConfiguration directProxy();
}
