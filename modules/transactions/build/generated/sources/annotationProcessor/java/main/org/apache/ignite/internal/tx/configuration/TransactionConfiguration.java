package org.apache.ignite.internal.tx.configuration;

import java.lang.Deprecated;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see TransactionConfigurationSchema
 */
public interface TransactionConfiguration extends ConfigurationTree<TransactionView, TransactionChange> {
    /**
     * @see TransactionConfigurationSchema#readOnlyTimeoutMillis
     */
    ConfigurationValue<Long> readOnlyTimeoutMillis();

    /**
     * @see TransactionConfigurationSchema#readWriteTimeoutMillis
     */
    ConfigurationValue<Long> readWriteTimeoutMillis();

    /**
     * @see TransactionConfigurationSchema#abandonedCheckTs
     */
    @Deprecated
    ConfigurationValue<Long> abandonedCheckTs();

    /**
     * @see TransactionConfigurationSchema#timeout
     */
    @Deprecated
    ConfigurationValue<Long> timeout();

    /**
     * @see TransactionConfigurationSchema#implicitTransactionTimeout
     */
    @Deprecated
    ConfigurationValue<Long> implicitTransactionTimeout();

    /**
     * @see TransactionConfigurationSchema#attemptsObtainLock
     */
    @Deprecated
    ConfigurationValue<Integer> attemptsObtainLock();

    /**
     * @see TransactionConfigurationSchema#txnResourceTtl
     */
    @Deprecated
    ConfigurationValue<Long> txnResourceTtl();

    /**
     * @see TransactionConfigurationSchema#rpcTimeout
     */
    @Deprecated
    ConfigurationValue<Long> rpcTimeout();

    /**
     * @see TransactionConfigurationSchema#deadlockPreventionPolicy
     */
    @Deprecated
    DeadlockPreventionPolicyConfiguration deadlockPreventionPolicy();

    @Override
    TransactionConfiguration directProxy();
}
