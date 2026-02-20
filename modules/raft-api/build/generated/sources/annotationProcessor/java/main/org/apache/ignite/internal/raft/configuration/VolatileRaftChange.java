package org.apache.ignite.internal.raft.configuration;

import java.util.function.Consumer;

/**
 * @see VolatileRaftConfigurationSchema
 */
public interface VolatileRaftChange extends VolatileRaftView {
    /**
     * @see VolatileRaftConfigurationSchema#logStorageBudget
     */
    LogStorageBudgetChange changeLogStorageBudget();

    /**
     * @see VolatileRaftConfigurationSchema#logStorageBudget
     */
    VolatileRaftChange changeLogStorageBudget(Consumer<LogStorageBudgetChange> logStorageBudget);
}
