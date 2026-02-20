package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see AbstractSslConfigurationSchema
 */
public interface AbstractSslView {
    /**
     * @see AbstractSslConfigurationSchema#enabled
     */
    boolean enabled();

    /**
     * @see AbstractSslConfigurationSchema#clientAuth
     */
    String clientAuth();

    /**
     * @see AbstractSslConfigurationSchema#ciphers
     */
    String ciphers();

    /**
     * @see AbstractSslConfigurationSchema#keyStore
     */
    KeyStoreView keyStore();

    /**
     * @see AbstractSslConfigurationSchema#trustStore
     */
    KeyStoreView trustStore();
}
