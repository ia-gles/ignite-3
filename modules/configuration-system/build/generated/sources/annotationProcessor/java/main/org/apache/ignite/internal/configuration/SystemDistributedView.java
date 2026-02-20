package org.apache.ignite.internal.configuration;

import org.apache.ignite.configuration.NamedListView;

/**
 * @see SystemDistributedConfigurationSchema
 */
public interface SystemDistributedView {
    /**
     * @see SystemDistributedConfigurationSchema#idleSafeTimeSyncIntervalMillis
     */
    long idleSafeTimeSyncIntervalMillis();

    /**
     * @see SystemDistributedConfigurationSchema#properties
     */
    NamedListView<? extends SystemPropertyView> properties();
}
