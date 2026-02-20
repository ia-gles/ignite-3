package org.apache.ignite.internal.sql.configuration.local;

/**
 * @see SqlExecutionLocalConfigurationSchema
 */
public interface SqlExecutionLocalView {
    /**
     * @see SqlExecutionLocalConfigurationSchema#threadCount
     */
    int threadCount();
}
