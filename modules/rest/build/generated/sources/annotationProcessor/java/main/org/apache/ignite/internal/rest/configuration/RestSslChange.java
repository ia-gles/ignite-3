package org.apache.ignite.internal.rest.configuration;

import org.apache.ignite.internal.network.configuration.AbstractSslChange;

/**
 * @see RestSslConfigurationSchema
 */
public interface RestSslChange extends RestSslView, AbstractSslChange {
    /**
     * @see RestSslConfigurationSchema#port
     */
    RestSslChange changePort(int port);
}
