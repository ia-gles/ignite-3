package org.apache.ignite.internal.storage.pagememory.configuration.schema;

/**
 * @see PageMemoryCheckpointConfigurationSchema
 */
public interface PageMemoryCheckpointChange extends PageMemoryCheckpointView {
    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalMillis
     */
    PageMemoryCheckpointChange changeIntervalMillis(long intervalMillis);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalDeviationPercent
     */
    PageMemoryCheckpointChange changeIntervalDeviationPercent(int intervalDeviationPercent);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointDelayMillis
     */
    PageMemoryCheckpointChange changeCheckpointDelayMillis(int checkpointDelayMillis);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointThreads
     */
    PageMemoryCheckpointChange changeCheckpointThreads(int checkpointThreads);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#compactionThreads
     */
    PageMemoryCheckpointChange changeCompactionThreads(int compactionThreads);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#readLockTimeoutMillis
     */
    PageMemoryCheckpointChange changeReadLockTimeoutMillis(long readLockTimeoutMillis);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#logReadLockThresholdTimeoutMillis
     */
    PageMemoryCheckpointChange changeLogReadLockThresholdTimeoutMillis(
            long logReadLockThresholdTimeoutMillis);

    /**
     * @see PageMemoryCheckpointConfigurationSchema#useAsyncFileIoFactory
     */
    PageMemoryCheckpointChange changeUseAsyncFileIoFactory(boolean useAsyncFileIoFactory);
}
