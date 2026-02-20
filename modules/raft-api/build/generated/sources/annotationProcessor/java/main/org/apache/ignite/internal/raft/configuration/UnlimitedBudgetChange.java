package org.apache.ignite.internal.raft.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see UnlimitedBudgetConfigurationSchema
 */
public interface UnlimitedBudgetChange extends UnlimitedBudgetView, LogStorageBudgetChange, PolymorphicChange {
}
