package org.apache.ignite.internal.sql.configuration.distributed;

/**
 * @see SqlDistributedConfigurationSchema
 */
public interface SqlDistributedView {
    /**
     * @see SqlDistributedConfigurationSchema#planner
     */
    SqlPlannerDistributedView planner();
}
