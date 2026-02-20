package org.apache.ignite.internal.storage.pagememory.configuration.schema;

/**
 * @see PageMemoryCheckpointConfigurationSchema
 */
public interface PageMemoryCheckpointView {
    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalMillis
     */
    long intervalMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#intervalDeviationPercent
     */
    int intervalDeviationPercent();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointDelayMillis
     */
    int checkpointDelayMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#checkpointThreads
     */
    int checkpointThreads();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#compactionThreads
     */
    int compactionThreads();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#readLockTimeoutMillis
     */
    long readLockTimeoutMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#logReadLockThresholdTimeoutMillis
     */
    long logReadLockThresholdTimeoutMillis();

    /**
     * @see PageMemoryCheckpointConfigurationSchema#useAsyncFileIoFactory
     */
    boolean useAsyncFileIoFactory();
}
