package org.apache.ignite.internal.configuration;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.configuration.NamedConfigurationTree;

/**
 * @see SystemDistributedConfigurationSchema
 */
public interface SystemDistributedConfiguration extends ConfigurationTree<SystemDistributedView, SystemDistributedChange> {
    /**
     * @see SystemDistributedConfigurationSchema#idleSafeTimeSyncIntervalMillis
     */
    ConfigurationValue<Long> idleSafeTimeSyncIntervalMillis();

    /**
     * @see SystemDistributedConfigurationSchema#properties
     */
    NamedConfigurationTree<SystemPropertyConfiguration, SystemPropertyView, SystemPropertyChange> properties(
            );

    @Override
    SystemDistributedConfiguration directProxy();
}
