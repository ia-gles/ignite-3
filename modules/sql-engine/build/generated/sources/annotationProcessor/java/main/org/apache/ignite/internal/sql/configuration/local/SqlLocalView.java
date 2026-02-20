package org.apache.ignite.internal.sql.configuration.local;

/**
 * @see SqlLocalConfigurationSchema
 */
public interface SqlLocalView {
    /**
     * @see SqlLocalConfigurationSchema#execution
     */
    SqlExecutionLocalView execution();

    /**
     * @see SqlLocalConfigurationSchema#planner
     */
    SqlPlannerLocalView planner();
}
