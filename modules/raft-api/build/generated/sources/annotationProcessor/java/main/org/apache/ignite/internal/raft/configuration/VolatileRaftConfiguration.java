package org.apache.ignite.internal.raft.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;

/**
 * @see VolatileRaftConfigurationSchema
 */
public interface VolatileRaftConfiguration extends ConfigurationTree<VolatileRaftView, VolatileRaftChange> {
    /**
     * @see VolatileRaftConfigurationSchema#logStorageBudget
     */
    LogStorageBudgetConfiguration logStorageBudget();

    @Override
    VolatileRaftConfiguration directProxy();
}
