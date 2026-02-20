package org.apache.ignite.internal.raft.configuration;

/**
 * @see VolatileRaftConfigurationSchema
 */
public interface VolatileRaftView {
    /**
     * @see VolatileRaftConfigurationSchema#logStorageBudget
     */
    LogStorageBudgetView logStorageBudget();
}
