package org.apache.ignite.client.handler.configuration;

import java.lang.String;
import org.apache.ignite.internal.network.configuration.SslView;

/**
 * @see ClientConnectorConfigurationSchema
 */
public interface ClientConnectorView {
    /**
     * @see ClientConnectorConfigurationSchema#port
     */
    int port();

    /**
     * @see ClientConnectorConfigurationSchema#listenAddresses
     */
    String[] listenAddresses();

    /**
     * @see ClientConnectorConfigurationSchema#connectTimeoutMillis
     */
    int connectTimeoutMillis();

    /**
     * @see ClientConnectorConfigurationSchema#idleTimeoutMillis
     */
    long idleTimeoutMillis();

    /**
     * @see ClientConnectorConfigurationSchema#sendServerExceptionStackTraceToClient
     */
    boolean sendServerExceptionStackTraceToClient();

    /**
     * @see ClientConnectorConfigurationSchema#ssl
     */
    SslView ssl();

    /**
     * @see ClientConnectorConfigurationSchema#metricsEnabled
     */
    boolean metricsEnabled();
}
