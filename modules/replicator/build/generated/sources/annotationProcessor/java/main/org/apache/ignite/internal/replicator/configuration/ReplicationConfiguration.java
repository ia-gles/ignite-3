package org.apache.ignite.internal.replicator.configuration;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ReplicationConfigurationSchema
 */
public interface ReplicationConfiguration extends ConfigurationTree<ReplicationView, ReplicationChange> {
    /**
     * @see ReplicationConfigurationSchema#idleSafeTimePropagationDurationMillis
     */
    ConfigurationValue<Long> idleSafeTimePropagationDurationMillis();

    /**
     * @see ReplicationConfigurationSchema#rpcTimeoutMillis
     */
    ConfigurationValue<Long> rpcTimeoutMillis();

    /**
     * @see ReplicationConfigurationSchema#leaseAgreementAcceptanceTimeLimitMillis
     */
    ConfigurationValue<Long> leaseAgreementAcceptanceTimeLimitMillis();

    /**
     * @see ReplicationConfigurationSchema#leaseExpirationIntervalMillis
     */
    ConfigurationValue<Long> leaseExpirationIntervalMillis();

    /**
     * @see ReplicationConfigurationSchema#replicaOperationRetryIntervalMillis
     */
    ConfigurationValue<Integer> replicaOperationRetryIntervalMillis();

    /**
     * @see ReplicationConfigurationSchema#batchSizeBytes
     */
    ConfigurationValue<Integer> batchSizeBytes();

    @Override
    ReplicationConfiguration directProxy();
}
