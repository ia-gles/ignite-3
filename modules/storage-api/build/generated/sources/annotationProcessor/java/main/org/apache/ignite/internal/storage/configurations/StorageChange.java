package org.apache.ignite.internal.storage.configurations;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;

/**
 * @see StorageConfigurationSchema
 */
public interface StorageChange extends StorageView {
    /**
     * @see StorageConfigurationSchema#engines
     */
    StorageEngineChange changeEngines();

    /**
     * @see StorageConfigurationSchema#engines
     */
    StorageChange changeEngines(Consumer<StorageEngineChange> engines);

    /**
     * @see StorageConfigurationSchema#profiles
     */
    NamedListChange<StorageProfileView, StorageProfileChange> changeProfiles();

    /**
     * @see StorageConfigurationSchema#profiles
     */
    StorageChange changeProfiles(
            Consumer<NamedListChange<StorageProfileView, StorageProfileChange>> profiles);
}
