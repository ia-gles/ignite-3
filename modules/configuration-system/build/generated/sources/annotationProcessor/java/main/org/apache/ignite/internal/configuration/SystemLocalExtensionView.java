package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersView;

/**
 * @see SystemLocalExtensionConfigurationSchema
 */
public interface SystemLocalExtensionView extends NodeView {
    /**
     * @see SystemLocalExtensionConfigurationSchema#system
     */
    SystemLocalView system();

    /**
     * @see SystemLocalExtensionConfigurationSchema#criticalWorkers
     */
    @Deprecated
    CriticalWorkersView criticalWorkers();
}
