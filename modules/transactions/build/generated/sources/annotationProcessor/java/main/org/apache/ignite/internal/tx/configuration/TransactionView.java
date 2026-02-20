package org.apache.ignite.internal.tx.configuration;

import java.lang.Deprecated;

/**
 * @see TransactionConfigurationSchema
 */
public interface TransactionView {
    /**
     * @see TransactionConfigurationSchema#readOnlyTimeoutMillis
     */
    long readOnlyTimeoutMillis();

    /**
     * @see TransactionConfigurationSchema#readWriteTimeoutMillis
     */
    long readWriteTimeoutMillis();

    /**
     * @see TransactionConfigurationSchema#abandonedCheckTs
     */
    @Deprecated
    long abandonedCheckTs();

    /**
     * @see TransactionConfigurationSchema#timeout
     */
    @Deprecated
    long timeout();

    /**
     * @see TransactionConfigurationSchema#implicitTransactionTimeout
     */
    @Deprecated
    long implicitTransactionTimeout();

    /**
     * @see TransactionConfigurationSchema#attemptsObtainLock
     */
    @Deprecated
    int attemptsObtainLock();

    /**
     * @see TransactionConfigurationSchema#txnResourceTtl
     */
    @Deprecated
    long txnResourceTtl();

    /**
     * @see TransactionConfigurationSchema#rpcTimeout
     */
    @Deprecated
    long rpcTimeout();

    /**
     * @see TransactionConfigurationSchema#deadlockPreventionPolicy
     */
    @Deprecated
    DeadlockPreventionPolicyView deadlockPreventionPolicy();
}
