package org.apache.ignite.internal.tx.configuration;

import java.lang.Deprecated;
import java.util.function.Consumer;

/**
 * @see TransactionConfigurationSchema
 */
public interface TransactionChange extends TransactionView {
    /**
     * @see TransactionConfigurationSchema#readOnlyTimeoutMillis
     */
    TransactionChange changeReadOnlyTimeoutMillis(long readOnlyTimeoutMillis);

    /**
     * @see TransactionConfigurationSchema#readWriteTimeoutMillis
     */
    TransactionChange changeReadWriteTimeoutMillis(long readWriteTimeoutMillis);

    /**
     * @see TransactionConfigurationSchema#abandonedCheckTs
     */
    @Deprecated
    TransactionChange changeAbandonedCheckTs(long abandonedCheckTs);

    /**
     * @see TransactionConfigurationSchema#timeout
     */
    @Deprecated
    TransactionChange changeTimeout(long timeout);

    /**
     * @see TransactionConfigurationSchema#implicitTransactionTimeout
     */
    @Deprecated
    TransactionChange changeImplicitTransactionTimeout(long implicitTransactionTimeout);

    /**
     * @see TransactionConfigurationSchema#attemptsObtainLock
     */
    @Deprecated
    TransactionChange changeAttemptsObtainLock(int attemptsObtainLock);

    /**
     * @see TransactionConfigurationSchema#txnResourceTtl
     */
    @Deprecated
    TransactionChange changeTxnResourceTtl(long txnResourceTtl);

    /**
     * @see TransactionConfigurationSchema#rpcTimeout
     */
    @Deprecated
    TransactionChange changeRpcTimeout(long rpcTimeout);

    /**
     * @see TransactionConfigurationSchema#deadlockPreventionPolicy
     */
    @Deprecated
    DeadlockPreventionPolicyChange changeDeadlockPreventionPolicy();

    /**
     * @see TransactionConfigurationSchema#deadlockPreventionPolicy
     */
    @Deprecated
    TransactionChange changeDeadlockPreventionPolicy(
            Consumer<DeadlockPreventionPolicyChange> deadlockPreventionPolicy);
}
