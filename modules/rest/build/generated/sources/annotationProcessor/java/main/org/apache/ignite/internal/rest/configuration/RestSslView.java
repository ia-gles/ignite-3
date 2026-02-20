package org.apache.ignite.internal.rest.configuration;

import org.apache.ignite.internal.network.configuration.AbstractSslView;

/**
 * @see RestSslConfigurationSchema
 */
public interface RestSslView extends AbstractSslView {
    /**
     * @see RestSslConfigurationSchema#port
     */
    int port();
}
