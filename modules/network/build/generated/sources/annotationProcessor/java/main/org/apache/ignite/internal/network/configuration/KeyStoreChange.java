package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see KeyStoreConfigurationSchema
 */
public interface KeyStoreChange extends KeyStoreView {
    /**
     * @see KeyStoreConfigurationSchema#type
     */
    KeyStoreChange changeType(String type);

    /**
     * @see KeyStoreConfigurationSchema#path
     */
    KeyStoreChange changePath(String path);

    /**
     * @see KeyStoreConfigurationSchema#password
     */
    KeyStoreChange changePassword(String password);
}
