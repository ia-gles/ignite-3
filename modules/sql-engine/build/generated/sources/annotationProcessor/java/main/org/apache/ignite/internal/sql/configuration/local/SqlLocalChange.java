package org.apache.ignite.internal.sql.configuration.local;

import java.util.function.Consumer;

/**
 * @see SqlLocalConfigurationSchema
 */
public interface SqlLocalChange extends SqlLocalView {
    /**
     * @see SqlLocalConfigurationSchema#execution
     */
    SqlExecutionLocalChange changeExecution();

    /**
     * @see SqlLocalConfigurationSchema#execution
     */
    SqlLocalChange changeExecution(Consumer<SqlExecutionLocalChange> execution);

    /**
     * @see SqlLocalConfigurationSchema#planner
     */
    SqlPlannerLocalChange changePlanner();

    /**
     * @see SqlLocalConfigurationSchema#planner
     */
    SqlLocalChange changePlanner(Consumer<SqlPlannerLocalChange> planner);
}
