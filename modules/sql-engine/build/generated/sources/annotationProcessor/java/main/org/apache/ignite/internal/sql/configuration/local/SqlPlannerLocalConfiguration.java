package org.apache.ignite.internal.sql.configuration.local;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SqlPlannerLocalConfigurationSchema
 */
public interface SqlPlannerLocalConfiguration extends ConfigurationTree<SqlPlannerLocalView, SqlPlannerLocalChange> {
    /**
     * @see SqlPlannerLocalConfigurationSchema#threadCount
     */
    ConfigurationValue<Integer> threadCount();

    @Override
    SqlPlannerLocalConfiguration directProxy();
}
