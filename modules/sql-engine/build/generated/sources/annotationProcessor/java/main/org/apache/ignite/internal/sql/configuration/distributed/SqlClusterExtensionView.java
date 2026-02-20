package org.apache.ignite.internal.sql.configuration.distributed;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see SqlClusterExtensionConfigurationSchema
 */
public interface SqlClusterExtensionView extends ClusterView {
    /**
     * @see SqlClusterExtensionConfigurationSchema#sql
     */
    SqlDistributedView sql();
}
