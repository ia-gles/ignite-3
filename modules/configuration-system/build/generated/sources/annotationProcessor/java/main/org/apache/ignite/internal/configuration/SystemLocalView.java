package org.apache.ignite.internal.configuration;

import java.lang.String;
import org.apache.ignite.configuration.NamedListView;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersView;

/**
 * @see SystemLocalConfigurationSchema
 */
public interface SystemLocalView {
    /**
     * @see SystemLocalConfigurationSchema#partitionsBasePath
     */
    String partitionsBasePath();

    /**
     * @see SystemLocalConfigurationSchema#partitionsLogPath
     */
    String partitionsLogPath();

    /**
     * @see SystemLocalConfigurationSchema#cmgPath
     */
    String cmgPath();

    /**
     * @see SystemLocalConfigurationSchema#metastoragePath
     */
    String metastoragePath();

    /**
     * @see SystemLocalConfigurationSchema#properties
     */
    NamedListView<? extends SystemPropertyView> properties();

    /**
     * @see SystemLocalConfigurationSchema#criticalWorkers
     */
    CriticalWorkersView criticalWorkers();
}
