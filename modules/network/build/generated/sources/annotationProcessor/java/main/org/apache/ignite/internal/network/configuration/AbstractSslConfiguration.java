package org.apache.ignite.internal.network.configuration;

import java.lang.Boolean;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see AbstractSslConfigurationSchema
 */
public interface AbstractSslConfiguration<VIEWT extends AbstractSslView, CHANGET extends AbstractSslChange> extends ConfigurationTree<VIEWT, CHANGET> {
    /**
     * @see AbstractSslConfigurationSchema#enabled
     */
    ConfigurationValue<Boolean> enabled();

    /**
     * @see AbstractSslConfigurationSchema#clientAuth
     */
    ConfigurationValue<String> clientAuth();

    /**
     * @see AbstractSslConfigurationSchema#ciphers
     */
    ConfigurationValue<String> ciphers();

    /**
     * @see AbstractSslConfigurationSchema#keyStore
     */
    KeyStoreConfiguration keyStore();

    /**
     * @see AbstractSslConfigurationSchema#trustStore
     */
    KeyStoreConfiguration trustStore();

    @Override
    AbstractSslConfiguration directProxy();
}
