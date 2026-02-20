package org.apache.ignite.internal.tx.configuration;

import java.lang.String;

/**
 * @see DeadlockPreventionPolicyConfigurationSchema
 */
public interface DeadlockPreventionPolicyView {
    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#txIdComparator
     */
    String txIdComparator();

    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#waitTimeout
     */
    long waitTimeout();
}
