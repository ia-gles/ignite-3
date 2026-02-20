package org.apache.ignite.internal.schema.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see GcExtensionConfigurationSchema
 */
public interface GcExtensionConfiguration extends ClusterConfiguration {
    RootKey<GcExtensionConfiguration, GcExtensionView, GcExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see GcExtensionConfigurationSchema#gc
     */
    GcConfiguration gc();

    @Override
    GcExtensionConfiguration directProxy();
}
