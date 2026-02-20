package org.apache.ignite.internal.rest.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see RestExtensionConfigurationSchema
 */
public interface RestExtensionConfiguration extends NodeConfiguration {
    RootKey<RestExtensionConfiguration, RestExtensionView, RestExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see RestExtensionConfigurationSchema#rest
     */
    RestConfiguration rest();

    @Override
    RestExtensionConfiguration directProxy();
}
