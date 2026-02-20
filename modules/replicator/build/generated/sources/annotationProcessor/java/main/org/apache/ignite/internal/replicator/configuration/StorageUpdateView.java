package org.apache.ignite.internal.replicator.configuration;

/**
 * @see StorageUpdateConfigurationSchema
 */
public interface StorageUpdateView {
    /**
     * @see StorageUpdateConfigurationSchema#batchByteLength
     */
    int batchByteLength();
}
