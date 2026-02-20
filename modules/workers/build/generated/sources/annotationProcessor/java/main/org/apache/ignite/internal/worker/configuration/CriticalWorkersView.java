package org.apache.ignite.internal.worker.configuration;

/**
 * @see CriticalWorkersConfigurationSchema
 */
public interface CriticalWorkersView {
    /**
     * @see CriticalWorkersConfigurationSchema#livenessCheckIntervalMillis
     */
    long livenessCheckIntervalMillis();

    /**
     * @see CriticalWorkersConfigurationSchema#maxAllowedLagMillis
     */
    long maxAllowedLagMillis();

    /**
     * @see CriticalWorkersConfigurationSchema#nettyThreadsHeartbeatIntervalMillis
     */
    long nettyThreadsHeartbeatIntervalMillis();
}
