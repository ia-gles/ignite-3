package org.apache.ignite.internal.raft.configuration;

import java.lang.Boolean;
import java.lang.Deprecated;
import java.lang.Double;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see RaftConfigurationSchema
 */
public interface RaftConfiguration extends ConfigurationTree<RaftView, RaftChange> {
    /**
     * @see RaftConfigurationSchema#installSnapshotTimeoutMillis
     */
    ConfigurationValue<Integer> installSnapshotTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#volatileRaft
     */
    VolatileRaftConfiguration volatileRaft();

    /**
     * @see RaftConfigurationSchema#retryTimeoutMillis
     */
    ConfigurationValue<Long> retryTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#retryDelayMillis
     */
    ConfigurationValue<Long> retryDelayMillis();

    /**
     * @see RaftConfigurationSchema#responseTimeoutMillis
     */
    ConfigurationValue<Long> responseTimeoutMillis();

    /**
     * @see RaftConfigurationSchema#fsync
     */
    ConfigurationValue<Boolean> fsync();

    /**
     * @see RaftConfigurationSchema#stripes
     */
    @Deprecated
    ConfigurationValue<Integer> stripes();

    /**
     * @see RaftConfigurationSchema#logStripesCount
     */
    @Deprecated
    ConfigurationValue<Integer> logStripesCount();

    /**
     * @see RaftConfigurationSchema#logYieldStrategy
     */
    ConfigurationValue<Boolean> logYieldStrategy();

    /**
     * @see RaftConfigurationSchema#maxInflightOverflowRate
     */
    ConfigurationValue<Double> maxInflightOverflowRate();

    /**
     * @see RaftConfigurationSchema#disruptor
     */
    DisruptorConfiguration disruptor();

    @Override
    RaftConfiguration directProxy();
}
