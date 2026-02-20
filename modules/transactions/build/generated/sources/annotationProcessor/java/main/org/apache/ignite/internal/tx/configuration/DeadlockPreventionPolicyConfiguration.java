package org.apache.ignite.internal.tx.configuration;

import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see DeadlockPreventionPolicyConfigurationSchema
 */
public interface DeadlockPreventionPolicyConfiguration extends ConfigurationTree<DeadlockPreventionPolicyView, DeadlockPreventionPolicyChange> {
    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#txIdComparator
     */
    ConfigurationValue<String> txIdComparator();

    /**
     * @see DeadlockPreventionPolicyConfigurationSchema#waitTimeout
     */
    ConfigurationValue<Long> waitTimeout();

    @Override
    DeadlockPreventionPolicyConfiguration directProxy();
}
