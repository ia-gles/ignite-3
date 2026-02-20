package org.apache.ignite.internal.sql.configuration.distributed;

import java.util.function.Consumer;

/**
 * @see SqlDistributedConfigurationSchema
 */
public interface SqlDistributedChange extends SqlDistributedView {
    /**
     * @see SqlDistributedConfigurationSchema#planner
     */
    SqlPlannerDistributedChange changePlanner();

    /**
     * @see SqlDistributedConfigurationSchema#planner
     */
    SqlDistributedChange changePlanner(Consumer<SqlPlannerDistributedChange> planner);
}
