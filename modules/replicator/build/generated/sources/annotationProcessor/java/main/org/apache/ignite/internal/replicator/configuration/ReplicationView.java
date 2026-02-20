package org.apache.ignite.internal.replicator.configuration;

/**
 * @see ReplicationConfigurationSchema
 */
public interface ReplicationView {
    /**
     * @see ReplicationConfigurationSchema#idleSafeTimePropagationDurationMillis
     */
    long idleSafeTimePropagationDurationMillis();

    /**
     * @see ReplicationConfigurationSchema#rpcTimeoutMillis
     */
    long rpcTimeoutMillis();

    /**
     * @see ReplicationConfigurationSchema#leaseAgreementAcceptanceTimeLimitMillis
     */
    long leaseAgreementAcceptanceTimeLimitMillis();

    /**
     * @see ReplicationConfigurationSchema#leaseExpirationIntervalMillis
     */
    long leaseExpirationIntervalMillis();

    /**
     * @see ReplicationConfigurationSchema#replicaOperationRetryIntervalMillis
     */
    int replicaOperationRetryIntervalMillis();

    /**
     * @see ReplicationConfigurationSchema#batchSizeBytes
     */
    int batchSizeBytes();
}
