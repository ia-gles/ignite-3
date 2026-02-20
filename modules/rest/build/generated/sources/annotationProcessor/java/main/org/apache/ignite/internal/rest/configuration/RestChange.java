package org.apache.ignite.internal.rest.configuration;

import java.util.function.Consumer;

/**
 * @see RestConfigurationSchema
 */
public interface RestChange extends RestView {
    /**
     * @see RestConfigurationSchema#port
     */
    RestChange changePort(int port);

    /**
     * @see RestConfigurationSchema#dualProtocol
     */
    RestChange changeDualProtocol(boolean dualProtocol);

    /**
     * @see RestConfigurationSchema#httpToHttpsRedirection
     */
    RestChange changeHttpToHttpsRedirection(boolean httpToHttpsRedirection);

    /**
     * @see RestConfigurationSchema#ssl
     */
    RestSslChange changeSsl();

    /**
     * @see RestConfigurationSchema#ssl
     */
    RestChange changeSsl(Consumer<RestSslChange> ssl);
}
