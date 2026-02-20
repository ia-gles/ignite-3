package org.apache.ignite.internal.sql.configuration.local;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SqlExecutionLocalConfigurationSchema
 */
public interface SqlExecutionLocalConfiguration extends ConfigurationTree<SqlExecutionLocalView, SqlExecutionLocalChange> {
    /**
     * @see SqlExecutionLocalConfigurationSchema#threadCount
     */
    ConfigurationValue<Integer> threadCount();

    @Override
    SqlExecutionLocalConfiguration directProxy();
}
