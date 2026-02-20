package org.apache.ignite.internal.worker.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see CriticalWorkersConfigurationSchema
 */
public interface CriticalWorkersConfiguration extends ConfigurationTree<CriticalWorkersView, CriticalWorkersChange> {
    /**
     * @see CriticalWorkersConfigurationSchema#livenessCheckIntervalMillis
     */
    ConfigurationValue<Long> livenessCheckIntervalMillis();

    /**
     * @see CriticalWorkersConfigurationSchema#maxAllowedLagMillis
     */
    ConfigurationValue<Long> maxAllowedLagMillis();

    /**
     * @see CriticalWorkersConfigurationSchema#nettyThreadsHeartbeatIntervalMillis
     */
    ConfigurationValue<Long> nettyThreadsHeartbeatIntervalMillis();

    @Override
    CriticalWorkersConfiguration directProxy();
}
