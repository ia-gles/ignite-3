package org.apache.ignite.client.handler.configuration;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.network.configuration.SslConfiguration;

/**
 * @see ClientConnectorConfigurationSchema
 */
public interface ClientConnectorConfiguration extends ConfigurationTree<ClientConnectorView, ClientConnectorChange> {
    /**
     * @see ClientConnectorConfigurationSchema#port
     */
    ConfigurationValue<Integer> port();

    /**
     * @see ClientConnectorConfigurationSchema#listenAddresses
     */
    ConfigurationValue<String[]> listenAddresses();

    /**
     * @see ClientConnectorConfigurationSchema#connectTimeoutMillis
     */
    ConfigurationValue<Integer> connectTimeoutMillis();

    /**
     * @see ClientConnectorConfigurationSchema#idleTimeoutMillis
     */
    ConfigurationValue<Long> idleTimeoutMillis();

    /**
     * @see ClientConnectorConfigurationSchema#sendServerExceptionStackTraceToClient
     */
    ConfigurationValue<Boolean> sendServerExceptionStackTraceToClient();

    /**
     * @see ClientConnectorConfigurationSchema#ssl
     */
    SslConfiguration ssl();

    /**
     * @see ClientConnectorConfigurationSchema#metricsEnabled
     */
    ConfigurationValue<Boolean> metricsEnabled();

    @Override
    ClientConnectorConfiguration directProxy();
}
