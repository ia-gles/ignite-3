package org.apache.ignite.internal.raft.configuration;

/**
 * @see DisruptorConfigurationSchema
 */
public interface DisruptorChange extends DisruptorView {
    /**
     * @see DisruptorConfigurationSchema#queueSize
     */
    DisruptorChange changeQueueSize(int queueSize);

    /**
     * @see DisruptorConfigurationSchema#stripes
     */
    DisruptorChange changeStripes(int stripes);

    /**
     * @see DisruptorConfigurationSchema#logManagerStripes
     */
    DisruptorChange changeLogManagerStripes(int logManagerStripes);
}
