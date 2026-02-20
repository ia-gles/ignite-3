package org.apache.ignite.internal.replicator.configuration;

/**
 * @see ReplicationConfigurationSchema
 */
public interface ReplicationChange extends ReplicationView {
    /**
     * @see ReplicationConfigurationSchema#idleSafeTimePropagationDurationMillis
     */
    ReplicationChange changeIdleSafeTimePropagationDurationMillis(
            long idleSafeTimePropagationDurationMillis);

    /**
     * @see ReplicationConfigurationSchema#rpcTimeoutMillis
     */
    ReplicationChange changeRpcTimeoutMillis(long rpcTimeoutMillis);

    /**
     * @see ReplicationConfigurationSchema#leaseAgreementAcceptanceTimeLimitMillis
     */
    ReplicationChange changeLeaseAgreementAcceptanceTimeLimitMillis(
            long leaseAgreementAcceptanceTimeLimitMillis);

    /**
     * @see ReplicationConfigurationSchema#leaseExpirationIntervalMillis
     */
    ReplicationChange changeLeaseExpirationIntervalMillis(long leaseExpirationIntervalMillis);

    /**
     * @see ReplicationConfigurationSchema#replicaOperationRetryIntervalMillis
     */
    ReplicationChange changeReplicaOperationRetryIntervalMillis(
            int replicaOperationRetryIntervalMillis);

    /**
     * @see ReplicationConfigurationSchema#batchSizeBytes
     */
    ReplicationChange changeBatchSizeBytes(int batchSizeBytes);
}
