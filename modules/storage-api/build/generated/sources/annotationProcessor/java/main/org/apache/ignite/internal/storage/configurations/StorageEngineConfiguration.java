package org.apache.ignite.internal.storage.configurations;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;

/**
 * @see StorageEngineConfigurationSchema
 */
public interface StorageEngineConfiguration extends ConfigurationTree<StorageEngineView, StorageEngineChange> {
    @Override
    StorageEngineConfiguration directProxy();
}
