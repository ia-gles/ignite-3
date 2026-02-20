package org.apache.ignite.internal.raft.configuration;

/**
 * @see DisruptorConfigurationSchema
 */
public interface DisruptorView {
    /**
     * @see DisruptorConfigurationSchema#queueSize
     */
    int queueSize();

    /**
     * @see DisruptorConfigurationSchema#stripes
     */
    int stripes();

    /**
     * @see DisruptorConfigurationSchema#logManagerStripes
     */
    int logManagerStripes();
}
