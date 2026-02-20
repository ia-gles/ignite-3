package org.apache.ignite.internal.sql.configuration.local;

/**
 * @see SqlPlannerLocalConfigurationSchema
 */
public interface SqlPlannerLocalChange extends SqlPlannerLocalView {
    /**
     * @see SqlPlannerLocalConfigurationSchema#threadCount
     */
    SqlPlannerLocalChange changeThreadCount(int threadCount);
}
