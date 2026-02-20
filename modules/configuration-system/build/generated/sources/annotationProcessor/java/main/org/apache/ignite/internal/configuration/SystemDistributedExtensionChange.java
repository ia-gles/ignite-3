package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;
import java.util.function.Consumer;

/**
 * @see SystemDistributedExtensionConfigurationSchema
 */
public interface SystemDistributedExtensionChange extends SystemDistributedExtensionView, ClusterChange {
    /**
     * @see SystemDistributedExtensionConfigurationSchema#system
     */
    SystemDistributedChange changeSystem();

    /**
     * @see SystemDistributedExtensionConfigurationSchema#system
     */
    SystemDistributedExtensionChange changeSystem(Consumer<SystemDistributedChange> system);

    /**
     * @see SystemDistributedExtensionConfigurationSchema#metaStorage
     */
    @Deprecated
    MetaStorageChange changeMetaStorage();

    /**
     * @see SystemDistributedExtensionConfigurationSchema#metaStorage
     */
    @Deprecated
    SystemDistributedExtensionChange changeMetaStorage(Consumer<MetaStorageChange> metaStorage);
}
