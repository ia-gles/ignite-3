package org.apache.ignite.internal.replicator.configuration;

/**
 * @see StorageUpdateConfigurationSchema
 */
public interface StorageUpdateChange extends StorageUpdateView {
    /**
     * @see StorageUpdateConfigurationSchema#batchByteLength
     */
    StorageUpdateChange changeBatchByteLength(int batchByteLength);
}
