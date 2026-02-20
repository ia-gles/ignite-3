package org.apache.ignite.internal.sql.configuration.distributed;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SqlPlannerDistributedConfigurationSchema
 */
public interface SqlPlannerDistributedConfiguration extends ConfigurationTree<SqlPlannerDistributedView, SqlPlannerDistributedChange> {
    /**
     * @see SqlPlannerDistributedConfigurationSchema#maxPlanningTimeMillis
     */
    ConfigurationValue<Long> maxPlanningTimeMillis();

    /**
     * @see SqlPlannerDistributedConfigurationSchema#estimatedNumberOfQueries
     */
    ConfigurationValue<Integer> estimatedNumberOfQueries();

    /**
     * @see SqlPlannerDistributedConfigurationSchema#planCacheExpiresAfterSeconds
     */
    ConfigurationValue<Integer> planCacheExpiresAfterSeconds();

    @Override
    SqlPlannerDistributedConfiguration directProxy();
}
