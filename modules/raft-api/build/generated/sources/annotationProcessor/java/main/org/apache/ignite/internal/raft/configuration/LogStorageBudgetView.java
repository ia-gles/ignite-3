package org.apache.ignite.internal.raft.configuration;

import java.lang.String;

/**
 * @see LogStorageBudgetConfigurationSchema
 */
public interface LogStorageBudgetView {
    /**
     * @see LogStorageBudgetConfigurationSchema#name
     */
    String name();
}
