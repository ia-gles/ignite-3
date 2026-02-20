package org.apache.ignite.internal.network.configuration;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see FileTransferConfigurationSchema
 */
public interface FileTransferConfiguration extends ConfigurationTree<FileTransferView, FileTransferChange> {
    /**
     * @see FileTransferConfigurationSchema#responseTimeoutMillis
     */
    ConfigurationValue<Long> responseTimeoutMillis();

    /**
     * @see FileTransferConfigurationSchema#chunkSizeBytes
     */
    ConfigurationValue<Integer> chunkSizeBytes();

    /**
     * @see FileTransferConfigurationSchema#threadPoolSize
     */
    ConfigurationValue<Integer> threadPoolSize();

    /**
     * @see FileTransferConfigurationSchema#maxConcurrentRequests
     */
    ConfigurationValue<Integer> maxConcurrentRequests();

    @Override
    FileTransferConfiguration directProxy();
}
