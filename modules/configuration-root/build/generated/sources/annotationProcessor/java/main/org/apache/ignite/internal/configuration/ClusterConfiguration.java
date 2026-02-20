package org.apache.ignite.internal.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.configuration.annotation.ConfigurationType;

/**
 * @see ClusterConfigurationSchema
 */
public interface ClusterConfiguration extends ConfigurationTree<ClusterView, ClusterChange> {
    RootKey<ClusterConfiguration, ClusterView, ClusterChange> KEY = new RootKey("ignite", ConfigurationType.DISTRIBUTED, ClusterConfigurationSchema.class, false);

    @Override
    ClusterConfiguration directProxy();
}
