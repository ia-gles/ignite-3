package org.apache.ignite.internal.sql.configuration.distributed;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;

/**
 * @see SqlDistributedConfigurationSchema
 */
public interface SqlDistributedConfiguration extends ConfigurationTree<SqlDistributedView, SqlDistributedChange> {
    /**
     * @see SqlDistributedConfigurationSchema#planner
     */
    SqlPlannerDistributedConfiguration planner();

    @Override
    SqlDistributedConfiguration directProxy();
}
