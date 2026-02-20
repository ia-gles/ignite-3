package org.apache.ignite.internal.configuration;

import java.lang.String;
import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersChange;

/**
 * @see SystemLocalConfigurationSchema
 */
public interface SystemLocalChange extends SystemLocalView {
    /**
     * @see SystemLocalConfigurationSchema#partitionsBasePath
     */
    SystemLocalChange changePartitionsBasePath(String partitionsBasePath);

    /**
     * @see SystemLocalConfigurationSchema#partitionsLogPath
     */
    SystemLocalChange changePartitionsLogPath(String partitionsLogPath);

    /**
     * @see SystemLocalConfigurationSchema#cmgPath
     */
    SystemLocalChange changeCmgPath(String cmgPath);

    /**
     * @see SystemLocalConfigurationSchema#metastoragePath
     */
    SystemLocalChange changeMetastoragePath(String metastoragePath);

    /**
     * @see SystemLocalConfigurationSchema#properties
     */
    NamedListChange<SystemPropertyView, SystemPropertyChange> changeProperties();

    /**
     * @see SystemLocalConfigurationSchema#properties
     */
    SystemLocalChange changeProperties(
            Consumer<NamedListChange<SystemPropertyView, SystemPropertyChange>> properties);

    /**
     * @see SystemLocalConfigurationSchema#criticalWorkers
     */
    CriticalWorkersChange changeCriticalWorkers();

    /**
     * @see SystemLocalConfigurationSchema#criticalWorkers
     */
    SystemLocalChange changeCriticalWorkers(Consumer<CriticalWorkersChange> criticalWorkers);
}
