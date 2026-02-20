package org.apache.ignite.internal.catalog.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see SchemaSynchronizationExtensionConfigurationSchema
 */
public interface SchemaSynchronizationExtensionConfiguration extends ClusterConfiguration {
    RootKey<SchemaSynchronizationExtensionConfiguration, SchemaSynchronizationExtensionView, SchemaSynchronizationExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see SchemaSynchronizationExtensionConfigurationSchema#schemaSync
     */
    SchemaSynchronizationConfiguration schemaSync();

    @Override
    SchemaSynchronizationExtensionConfiguration directProxy();
}
