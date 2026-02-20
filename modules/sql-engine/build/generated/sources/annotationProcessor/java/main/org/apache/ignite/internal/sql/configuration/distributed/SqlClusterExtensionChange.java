package org.apache.ignite.internal.sql.configuration.distributed;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see SqlClusterExtensionConfigurationSchema
 */
public interface SqlClusterExtensionChange extends SqlClusterExtensionView, ClusterChange {
    /**
     * @see SqlClusterExtensionConfigurationSchema#sql
     */
    SqlDistributedChange changeSql();

    /**
     * @see SqlClusterExtensionConfigurationSchema#sql
     */
    SqlClusterExtensionChange changeSql(Consumer<SqlDistributedChange> sql);
}
