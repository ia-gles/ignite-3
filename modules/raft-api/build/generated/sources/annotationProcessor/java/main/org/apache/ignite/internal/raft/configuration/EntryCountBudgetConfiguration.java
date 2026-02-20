package org.apache.ignite.internal.raft.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see EntryCountBudgetConfigurationSchema
 */
public interface EntryCountBudgetConfiguration extends LogStorageBudgetConfiguration {
    /**
     * @see EntryCountBudgetConfigurationSchema#entriesCountLimit
     */
    ConfigurationValue<Long> entriesCountLimit();

    @Override
    EntryCountBudgetConfiguration directProxy();
}
