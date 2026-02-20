package org.apache.ignite.internal.network.configuration;

import java.lang.String;
import java.util.function.Consumer;

/**
 * @see AbstractSslConfigurationSchema
 */
public interface AbstractSslChange extends AbstractSslView {
    /**
     * @see AbstractSslConfigurationSchema#enabled
     */
    AbstractSslChange changeEnabled(boolean enabled);

    /**
     * @see AbstractSslConfigurationSchema#clientAuth
     */
    AbstractSslChange changeClientAuth(String clientAuth);

    /**
     * @see AbstractSslConfigurationSchema#ciphers
     */
    AbstractSslChange changeCiphers(String ciphers);

    /**
     * @see AbstractSslConfigurationSchema#keyStore
     */
    KeyStoreChange changeKeyStore();

    /**
     * @see AbstractSslConfigurationSchema#keyStore
     */
    AbstractSslChange changeKeyStore(Consumer<KeyStoreChange> keyStore);

    /**
     * @see AbstractSslConfigurationSchema#trustStore
     */
    KeyStoreChange changeTrustStore();

    /**
     * @see AbstractSslConfigurationSchema#trustStore
     */
    AbstractSslChange changeTrustStore(Consumer<KeyStoreChange> trustStore);
}
