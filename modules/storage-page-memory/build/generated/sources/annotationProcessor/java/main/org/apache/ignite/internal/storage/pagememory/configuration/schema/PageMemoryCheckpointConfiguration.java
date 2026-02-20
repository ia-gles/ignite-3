package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see PageMemoryCheckpointConfigurationSchema
 */
public interface PageMemoryCheckpointConfiguration extends ConfigurationTree<PageMemoryCheckpointView, PageMemoryCheckpointChange> {
    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalMillis
     */
    ConfigurationValue<Long> intervalMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalDeviationPercent
     */
    ConfigurationValue<Integer> intervalDeviationPercent();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointDelayMillis
     */
    ConfigurationValue<Integer> checkpointDelayMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointThreads
     */
    ConfigurationValue<Integer> checkpointThreads();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#compactionThreads
     */
    ConfigurationValue<Integer> compactionThreads();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#readLockTimeoutMillis
     */
    ConfigurationValue<Long> readLockTimeoutMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#logReadLockThresholdTimeoutMillis
     */
    ConfigurationValue<Long> logReadLockThresholdTimeoutMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#useAsyncFileIoFactory
     */
    ConfigurationValue<Boolean> useAsyncFileIoFactory();

    @Override
    PageMemoryCheckpointConfiguration directProxy();
}
