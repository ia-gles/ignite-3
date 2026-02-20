package org.apache.ignite.internal.raft.configuration;

import java.lang.Override;

/**
 * @see UnlimitedBudgetConfigurationSchema
 */
public interface UnlimitedBudgetConfiguration extends LogStorageBudgetConfiguration {
    @Override
    UnlimitedBudgetConfiguration directProxy();
}
