package org.apache.ignite.internal.sql.configuration.distributed;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see SqlClusterExtensionConfigurationSchema
 */
public interface SqlClusterExtensionConfiguration extends ClusterConfiguration {
    RootKey<SqlClusterExtensionConfiguration, SqlClusterExtensionView, SqlClusterExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see SqlClusterExtensionConfigurationSchema#sql
     */
    SqlDistributedConfiguration sql();

    @Override
    SqlClusterExtensionConfiguration directProxy();
}
