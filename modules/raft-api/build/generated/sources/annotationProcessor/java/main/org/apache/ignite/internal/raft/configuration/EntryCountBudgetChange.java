package org.apache.ignite.internal.raft.configuration;

import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see EntryCountBudgetConfigurationSchema
 */
public interface EntryCountBudgetChange extends EntryCountBudgetView, LogStorageBudgetChange, PolymorphicChange {
    /**
     * @see EntryCountBudgetConfigurationSchema#entriesCountLimit
     */
    EntryCountBudgetChange changeEntriesCountLimit(long entriesCountLimit);
}
