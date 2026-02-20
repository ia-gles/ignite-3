package org.apache.ignite.internal.network.configuration;

import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see MulticastNodeFinderConfigurationSchema
 */
public interface MulticastNodeFinderConfiguration extends NodeFinderConfiguration {
    /**
     * @see MulticastNodeFinderConfigurationSchema#group
     */
    ConfigurationValue<String> group();

    /**
     * @see MulticastNodeFinderConfigurationSchema#port
     */
    ConfigurationValue<Integer> port();

    /**
     * @see MulticastNodeFinderConfigurationSchema#resultWaitTimeMillis
     */
    ConfigurationValue<Integer> resultWaitTimeMillis();

    /**
     * @see MulticastNodeFinderConfigurationSchema#ttl
     */
    ConfigurationValue<Integer> ttl();

    @Override
    MulticastNodeFinderConfiguration directProxy();
}
