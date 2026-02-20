package org.apache.ignite.internal.sql.configuration.local;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;

/**
 * @see SqlLocalConfigurationSchema
 */
public interface SqlLocalConfiguration extends ConfigurationTree<SqlLocalView, SqlLocalChange> {
    /**
     * @see SqlLocalConfigurationSchema#execution
     */
    SqlExecutionLocalConfiguration execution();

    /**
     * @see SqlLocalConfigurationSchema#planner
     */
    SqlPlannerLocalConfiguration planner();

    @Override
    SqlLocalConfiguration directProxy();
}
