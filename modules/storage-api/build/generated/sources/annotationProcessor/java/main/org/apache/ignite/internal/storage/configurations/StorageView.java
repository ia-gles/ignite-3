package org.apache.ignite.internal.storage.configurations;

import org.apache.ignite.configuration.NamedListView;

/**
 * @see StorageConfigurationSchema
 */
public interface StorageView {
    /**
     * @see StorageConfigurationSchema#engines
     */
    StorageEngineView engines();

    /**
     * @see StorageConfigurationSchema#profiles
     */
    NamedListView<? extends StorageProfileView> profiles();
}
