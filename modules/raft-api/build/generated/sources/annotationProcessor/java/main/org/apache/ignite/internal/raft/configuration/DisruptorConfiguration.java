package org.apache.ignite.internal.raft.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see DisruptorConfigurationSchema
 */
public interface DisruptorConfiguration extends ConfigurationTree<DisruptorView, DisruptorChange> {
    /**
     * @see DisruptorConfigurationSchema#queueSize
     */
    ConfigurationValue<Integer> queueSize();

    /**
     * @see DisruptorConfigurationSchema#stripes
     */
    ConfigurationValue<Integer> stripes();

    /**
     * @see DisruptorConfigurationSchema#logManagerStripes
     */
    ConfigurationValue<Integer> logManagerStripes();

    @Override
    DisruptorConfiguration directProxy();
}
