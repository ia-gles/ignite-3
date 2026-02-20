package org.apache.ignite.internal.network.configuration;

/**
 * @see FileTransferConfigurationSchema
 */
public interface FileTransferChange extends FileTransferView {
    /**
     * @see FileTransferConfigurationSchema#responseTimeoutMillis
     */
    FileTransferChange changeResponseTimeoutMillis(long responseTimeoutMillis);

    /**
     * @see FileTransferConfigurationSchema#chunkSizeBytes
     */
    FileTransferChange changeChunkSizeBytes(int chunkSizeBytes);

    /**
     * @see FileTransferConfigurationSchema#threadPoolSize
     */
    FileTransferChange changeThreadPoolSize(int threadPoolSize);

    /**
     * @see FileTransferConfigurationSchema#maxConcurrentRequests
     */
    FileTransferChange changeMaxConcurrentRequests(int maxConcurrentRequests);
}
