package org.apache.ignite.internal.raft.configuration;

import java.lang.Deprecated;
import java.util.function.Consumer;

/**
 * @see RaftConfigurationSchema
 */
public interface RaftChange extends RaftView {
    /**
     * @see RaftConfigurationSchema#installSnapshotTimeoutMillis
     */
    RaftChange changeInstallSnapshotTimeoutMillis(int installSnapshotTimeoutMillis);

    /**
     * @see RaftConfigurationSchema#volatileRaft
     */
    VolatileRaftChange changeVolatileRaft();

    /**
     * @see RaftConfigurationSchema#volatileRaft
     */
    RaftChange changeVolatileRaft(Consumer<VolatileRaftChange> volatileRaft);

    /**
     * @see RaftConfigurationSchema#retryTimeoutMillis
     */
    RaftChange changeRetryTimeoutMillis(long retryTimeoutMillis);

    /**
     * @see RaftConfigurationSchema#retryDelayMillis
     */
    RaftChange changeRetryDelayMillis(long retryDelayMillis);

    /**
     * @see RaftConfigurationSchema#responseTimeoutMillis
     */
    RaftChange changeResponseTimeoutMillis(long responseTimeoutMillis);

    /**
     * @see RaftConfigurationSchema#fsync
     */
    RaftChange changeFsync(boolean fsync);

    /**
     * @see RaftConfigurationSchema#stripes
     */
    @Deprecated
    RaftChange changeStripes(int stripes);

    /**
     * @see RaftConfigurationSchema#logStripesCount
     */
    @Deprecated
    RaftChange changeLogStripesCount(int logStripesCount);

    /**
     * @see RaftConfigurationSchema#logYieldStrategy
     */
    RaftChange changeLogYieldStrategy(boolean logYieldStrategy);

    /**
     * @see RaftConfigurationSchema#maxInflightOverflowRate
     */
    RaftChange changeMaxInflightOverflowRate(double maxInflightOverflowRate);

    /**
     * @see RaftConfigurationSchema#disruptor
     */
    DisruptorChange changeDisruptor();

    /**
     * @see RaftConfigurationSchema#disruptor
     */
    RaftChange changeDisruptor(Consumer<DisruptorChange> disruptor);
}
