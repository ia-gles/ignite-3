package org.apache.ignite.internal.security.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see SecurityExtensionConfigurationSchema
 */
public interface SecurityExtensionConfiguration extends ClusterConfiguration {
    RootKey<SecurityExtensionConfiguration, SecurityExtensionView, SecurityExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see SecurityExtensionConfigurationSchema#security
     */
    SecurityConfiguration security();

    @Override
    SecurityExtensionConfiguration directProxy();
}
