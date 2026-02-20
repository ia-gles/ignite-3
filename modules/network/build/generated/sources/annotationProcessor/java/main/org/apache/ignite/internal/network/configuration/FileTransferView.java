package org.apache.ignite.internal.network.configuration;

/**
 * @see FileTransferConfigurationSchema
 */
public interface FileTransferView {
    /**
     * @see FileTransferConfigurationSchema#responseTimeoutMillis
     */
    long responseTimeoutMillis();

    /**
     * @see FileTransferConfigurationSchema#chunkSizeBytes
     */
    int chunkSizeBytes();

    /**
     * @see FileTransferConfigurationSchema#threadPoolSize
     */
    int threadPoolSize();

    /**
     * @see FileTransferConfigurationSchema#maxConcurrentRequests
     */
    int maxConcurrentRequests();
}
