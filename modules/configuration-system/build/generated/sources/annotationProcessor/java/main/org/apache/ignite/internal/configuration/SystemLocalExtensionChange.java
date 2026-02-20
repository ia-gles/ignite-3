package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;
import java.util.function.Consumer;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersChange;

/**
 * @see SystemLocalExtensionConfigurationSchema
 */
public interface SystemLocalExtensionChange extends SystemLocalExtensionView, NodeChange {
    /**
     * @see SystemLocalExtensionConfigurationSchema#system
     */
    SystemLocalChange changeSystem();

    /**
     * @see SystemLocalExtensionConfigurationSchema#system
     */
    SystemLocalExtensionChange changeSystem(Consumer<SystemLocalChange> system);

    /**
     * @see SystemLocalExtensionConfigurationSchema#criticalWorkers
     */
    @Deprecated
    CriticalWorkersChange changeCriticalWorkers();

    /**
     * @see SystemLocalExtensionConfigurationSchema#criticalWorkers
     */
    @Deprecated
    SystemLocalExtensionChange changeCriticalWorkers(
            Consumer<CriticalWorkersChange> criticalWorkers);
}
