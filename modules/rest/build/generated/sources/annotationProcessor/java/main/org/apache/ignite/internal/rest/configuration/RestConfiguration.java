package org.apache.ignite.internal.rest.configuration;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see RestConfigurationSchema
 */
public interface RestConfiguration extends ConfigurationTree<RestView, RestChange> {
    /**
     * @see RestConfigurationSchema#port
     */
    ConfigurationValue<Integer> port();

    /**
     * @see RestConfigurationSchema#dualProtocol
     */
    ConfigurationValue<Boolean> dualProtocol();

    /**
     * @see RestConfigurationSchema#httpToHttpsRedirection
     */
    ConfigurationValue<Boolean> httpToHttpsRedirection();

    /**
     * @see RestConfigurationSchema#ssl
     */
    RestSslConfiguration ssl();

    @Override
    RestConfiguration directProxy();
}
