package org.apache.ignite.internal.replicator.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see StorageUpdateConfigurationSchema
 */
public interface StorageUpdateConfiguration extends ConfigurationTree<StorageUpdateView, StorageUpdateChange> {
    /**
     * @see StorageUpdateConfigurationSchema#batchByteLength
     */
    ConfigurationValue<Integer> batchByteLength();

    @Override
    StorageUpdateConfiguration directProxy();
}
