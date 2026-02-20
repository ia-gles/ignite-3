package org.apache.ignite.internal.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see MetaStorageConfigurationSchema
 */
public interface MetaStorageConfiguration extends ConfigurationTree<MetaStorageView, MetaStorageChange> {
    /**
     * @see MetaStorageConfigurationSchema#idleSyncTimeInterval
     */
    ConfigurationValue<Long> idleSyncTimeInterval();

    @Override
    MetaStorageConfiguration directProxy();
}
