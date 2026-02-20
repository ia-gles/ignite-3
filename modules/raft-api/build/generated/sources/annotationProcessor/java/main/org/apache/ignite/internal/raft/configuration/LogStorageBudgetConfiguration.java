package org.apache.ignite.internal.raft.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see LogStorageBudgetConfigurationSchema
 */
public interface LogStorageBudgetConfiguration extends ConfigurationTree<LogStorageBudgetView, LogStorageBudgetChange> {
    /**
     * @see LogStorageBudgetConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    @Override
    LogStorageBudgetConfiguration directProxy();
}
