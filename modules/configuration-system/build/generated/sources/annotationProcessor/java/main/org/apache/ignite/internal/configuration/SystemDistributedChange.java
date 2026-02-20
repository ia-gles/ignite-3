package org.apache.ignite.internal.configuration;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;

/**
 * @see SystemDistributedConfigurationSchema
 */
public interface SystemDistributedChange extends SystemDistributedView {
    /**
     * @see SystemDistributedConfigurationSchema#idleSafeTimeSyncIntervalMillis
     */
    SystemDistributedChange changeIdleSafeTimeSyncIntervalMillis(
            long idleSafeTimeSyncIntervalMillis);

    /**
     * @see SystemDistributedConfigurationSchema#properties
     */
    NamedListChange<SystemPropertyView, SystemPropertyChange> changeProperties();

    /**
     * @see SystemDistributedConfigurationSchema#properties
     */
    SystemDistributedChange changeProperties(
            Consumer<NamedListChange<SystemPropertyView, SystemPropertyChange>> properties);
}
