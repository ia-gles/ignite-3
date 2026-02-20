package org.apache.ignite.client.handler.configuration;

import java.lang.String;
import java.util.function.Consumer;
import org.apache.ignite.internal.network.configuration.SslChange;

/**
 * @see ClientConnectorConfigurationSchema
 */
public interface ClientConnectorChange extends ClientConnectorView {
    /**
     * @see ClientConnectorConfigurationSchema#port
     */
    ClientConnectorChange changePort(int port);

    /**
     * @see ClientConnectorConfigurationSchema#listenAddresses
     */
    ClientConnectorChange changeListenAddresses(String... listenAddresses);

    /**
     * @see ClientConnectorConfigurationSchema#connectTimeoutMillis
     */
    ClientConnectorChange changeConnectTimeoutMillis(int connectTimeoutMillis);

    /**
     * @see ClientConnectorConfigurationSchema#idleTimeoutMillis
     */
    ClientConnectorChange changeIdleTimeoutMillis(long idleTimeoutMillis);

    /**
     * @see ClientConnectorConfigurationSchema#sendServerExceptionStackTraceToClient
     */
    ClientConnectorChange changeSendServerExceptionStackTraceToClient(
            boolean sendServerExceptionStackTraceToClient);

    /**
     * @see ClientConnectorConfigurationSchema#ssl
     */
    SslChange changeSsl();

    /**
     * @see ClientConnectorConfigurationSchema#ssl
     */
    ClientConnectorChange changeSsl(Consumer<SslChange> ssl);

    /**
     * @see ClientConnectorConfigurationSchema#metricsEnabled
     */
    ClientConnectorChange changeMetricsEnabled(boolean metricsEnabled);
}
