package org.apache.ignite.internal.worker.configuration;

/**
 * @see CriticalWorkersConfigurationSchema
 */
public interface CriticalWorkersChange extends CriticalWorkersView {
    /**
     * @see CriticalWorkersConfigurationSchema#livenessCheckIntervalMillis
     */
    CriticalWorkersChange changeLivenessCheckIntervalMillis(long livenessCheckIntervalMillis);

    /**
     * @see CriticalWorkersConfigurationSchema#maxAllowedLagMillis
     */
    CriticalWorkersChange changeMaxAllowedLagMillis(long maxAllowedLagMillis);

    /**
     * @see CriticalWorkersConfigurationSchema#nettyThreadsHeartbeatIntervalMillis
     */
    CriticalWorkersChange changeNettyThreadsHeartbeatIntervalMillis(
            long nettyThreadsHeartbeatIntervalMillis);
}
