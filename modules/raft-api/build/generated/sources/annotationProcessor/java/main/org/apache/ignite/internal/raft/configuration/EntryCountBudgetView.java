package org.apache.ignite.internal.raft.configuration;

/**
 * @see EntryCountBudgetConfigurationSchema
 */
public interface EntryCountBudgetView extends LogStorageBudgetView {
    /**
     * @see EntryCountBudgetConfigurationSchema#entriesCountLimit
     */
    long entriesCountLimit();
}
