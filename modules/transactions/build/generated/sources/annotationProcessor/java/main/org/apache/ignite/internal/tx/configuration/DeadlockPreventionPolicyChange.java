package org.apache.ignite.internal.tx.configuration;

import java.lang.String;

/**
 * @see DeadlockPreventionPolicyConfigurationSchema
 */
public interface DeadlockPreventionPolicyChange extends DeadlockPreventionPolicyView {
    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#txIdComparator
     */
    DeadlockPreventionPolicyChange changeTxIdComparator(String txIdComparator);

    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#waitTimeout
     */
    DeadlockPreventionPolicyChange changeWaitTimeout(long waitTimeout);
}
