package org.apache.ignite.internal.sql.configuration.distributed;

/**
 * @see SqlPlannerDistributedConfigurationSchema
 */
public interface SqlPlannerDistributedChange extends SqlPlannerDistributedView {
    /**
     * @see SqlPlannerDistributedConfigurationSchema#maxPlanningTimeMillis
     */
    SqlPlannerDistributedChange changeMaxPlanningTimeMillis(long maxPlanningTimeMillis);

    /**
     * @see SqlPlannerDistributedConfigurationSchema#estimatedNumberOfQueries
     */
    SqlPlannerDistributedChange changeEstimatedNumberOfQueries(int estimatedNumberOfQueries);

    /**
     * @see SqlPlannerDistributedConfigurationSchema#planCacheExpiresAfterSeconds
     */
    SqlPlannerDistributedChange changePlanCacheExpiresAfterSeconds(
            int planCacheExpiresAfterSeconds);
}
