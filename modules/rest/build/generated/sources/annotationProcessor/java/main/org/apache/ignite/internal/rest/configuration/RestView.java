package org.apache.ignite.internal.rest.configuration;

/**
 * @see RestConfigurationSchema
 */
public interface RestView {
    /**
     * @see RestConfigurationSchema#port
     */
    int port();

    /**
     * @see RestConfigurationSchema#dualProtocol
     */
    boolean dualProtocol();

    /**
     * @see RestConfigurationSchema#httpToHttpsRedirection
     */
    boolean httpToHttpsRedirection();

    /**
     * @see RestConfigurationSchema#ssl
     */
    RestSslView ssl();
}
