package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see KeyStoreConfigurationSchema
 */
public interface KeyStoreView {
    /**
     * @see KeyStoreConfigurationSchema#type
     */
    String type();

    /**
     * @see KeyStoreConfigurationSchema#path
     */
    String path();

    /**
     * @see KeyStoreConfigurationSchema#password
     */
    String password();
}
