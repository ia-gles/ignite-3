package org.apache.ignite.internal.network.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see StaticNodeFinderConfigurationSchema
 */
public interface StaticNodeFinderConfiguration extends NodeFinderConfiguration {
    /**
     * @see StaticNodeFinderConfigurationSchema#netClusterNodes
     */
    ConfigurationValue<String[]> netClusterNodes();

    @Override
    StaticNodeFinderConfiguration directProxy();
}
