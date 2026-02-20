package org.apache.ignite.internal.sql.configuration.distributed;

/**
 * @see SqlPlannerDistributedConfigurationSchema
 */
public interface SqlPlannerDistributedView {
    /**
     * @see SqlPlannerDistributedConfigurationSchema#maxPlanningTimeMillis
     */
    long maxPlanningTimeMillis();

    /**
     * @see SqlPlannerDistributedConfigurationSchema#estimatedNumberOfQueries
     */
    int estimatedNumberOfQueries();

    /**
     * @see SqlPlannerDistributedConfigurationSchema#planCacheExpiresAfterSeconds
     */
    int planCacheExpiresAfterSeconds();
}
