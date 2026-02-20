package org.apache.ignite.internal.sql.configuration.local;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see SqlNodeExtensionConfigurationSchema
 */
public interface SqlNodeExtensionChange extends SqlNodeExtensionView, NodeChange {
    /**
     * @see SqlNodeExtensionConfigurationSchema#sql
     */
    SqlLocalChange changeSql();

    /**
     * @see SqlNodeExtensionConfigurationSchema#sql
     */
    SqlNodeExtensionChange changeSql(Consumer<SqlLocalChange> sql);
}
