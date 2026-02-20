package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;

/**
 * @see SystemDistributedExtensionConfigurationSchema
 */
public interface SystemDistributedExtensionView extends ClusterView {
    /**
     * @see SystemDistributedExtensionConfigurationSchema#system
     */
    SystemDistributedView system();

    /**
     * @see SystemDistributedExtensionConfigurationSchema#metaStorage
     */
    @Deprecated
    MetaStorageView metaStorage();
}
