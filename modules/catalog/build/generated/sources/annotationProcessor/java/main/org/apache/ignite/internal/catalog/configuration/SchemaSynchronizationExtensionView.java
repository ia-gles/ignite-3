package org.apache.ignite.internal.catalog.configuration;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see SchemaSynchronizationExtensionConfigurationSchema
 */
public interface SchemaSynchronizationExtensionView extends ClusterView {
    /**
     * @see SchemaSynchronizationExtensionConfigurationSchema#schemaSync
     */
    SchemaSynchronizationView schemaSync();
}
