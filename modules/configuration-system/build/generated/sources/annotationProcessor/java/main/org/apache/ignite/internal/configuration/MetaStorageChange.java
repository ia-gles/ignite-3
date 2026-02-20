package org.apache.ignite.internal.configuration;

/**
 * @see MetaStorageConfigurationSchema
 */
public interface MetaStorageChange extends MetaStorageView {
    /**
     * @see MetaStorageConfigurationSchema#idleSyncTimeInterval
     */
    MetaStorageChange changeIdleSyncTimeInterval(long idleSyncTimeInterval);
}
