package org.apache.ignite.internal.rest.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.network.configuration.AbstractSslConfiguration;

/**
 * @see RestSslConfigurationSchema
 */
public interface RestSslConfiguration extends AbstractSslConfiguration<RestSslView, RestSslChange> {
    /**
     * @see RestSslConfigurationSchema#port
     */
    ConfigurationValue<Integer> port();

    @Override
    RestSslConfiguration directProxy();
}
