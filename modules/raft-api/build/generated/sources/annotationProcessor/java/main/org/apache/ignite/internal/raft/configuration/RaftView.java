package org.apache.ignite.internal.raft.configuration;

import java.lang.Deprecated;

/**
 * @see RaftConfigurationSchema
 */
public interface RaftView {
    /**
     * @see RaftConfigurationSchema#installSnapshotTimeoutMillis
     */
    int installSnapshotTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#volatileRaft
     */
    VolatileRaftView volatileRaft();

    /**
     * @see RaftConfigurationSchema#retryTimeoutMillis
     */
    long retryTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#retryDelayMillis
     */
    long retryDelayMillis();

    /**
     * @see RaftConfigurationSchema#responseTimeoutMillis
     */
    long responseTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#fsync
     */
    boolean fsync();

    /**
     * @see RaftConfigurationSchema#stripes
     */
    @Deprecated
    int stripes();

    /**
     * @see RaftConfigurationSchema#logStripesCount
     */
    @Deprecated
    int logStripesCount();

    /**
     * @see RaftConfigurationSchema#logYieldStrategy
     */
    boolean logYieldStrategy();

    /**
     * @see RaftConfigurationSchema#maxInflightOverflowRate
     */
    double maxInflightOverflowRate();

    /**
     * @see RaftConfigurationSchema#disruptor
     */
    DisruptorView disruptor();
}
