package org.apache.ignite.internal.configuration;

/**
 * @see MetaStorageConfigurationSchema
 */
public interface MetaStorageView {
    /**
     * @see MetaStorageConfigurationSchema#idleSyncTimeInterval
     */
    long idleSyncTimeInterval();
}
