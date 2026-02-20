package org.apache.ignite.internal.sql.configuration.local;

/**
 * @see SqlExecutionLocalConfigurationSchema
 */
public interface SqlExecutionLocalChange extends SqlExecutionLocalView {
    /**
     * @see SqlExecutionLocalConfigurationSchema#threadCount
     */
    SqlExecutionLocalChange changeThreadCount(int threadCount);
}
