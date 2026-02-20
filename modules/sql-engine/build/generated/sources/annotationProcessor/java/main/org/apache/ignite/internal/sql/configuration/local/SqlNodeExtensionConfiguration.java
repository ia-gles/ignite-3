package org.apache.ignite.internal.sql.configuration.local;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see SqlNodeExtensionConfigurationSchema
 */
public interface SqlNodeExtensionConfiguration extends NodeConfiguration {
    RootKey<SqlNodeExtensionConfiguration, SqlNodeExtensionView, SqlNodeExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see SqlNodeExtensionConfigurationSchema#sql
     */
    SqlLocalConfiguration sql();

    @Override
    SqlNodeExtensionConfiguration directProxy();
}
