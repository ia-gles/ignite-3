package org.apache.ignite.internal.catalog.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see SchemaSynchronizationExtensionConfigurationSchema
 */
public interface SchemaSynchronizationExtensionChange extends SchemaSynchronizationExtensionView, ClusterChange {
    /**
     * @see SchemaSynchronizationExtensionConfigurationSchema#schemaSync
     */
    SchemaSynchronizationChange changeSchemaSync();

    /**
     * @see SchemaSynchronizationExtensionConfigurationSchema#schemaSync
     */
    SchemaSynchronizationExtensionChange changeSchemaSync(
            Consumer<SchemaSynchronizationChange> schemaSync);
}
