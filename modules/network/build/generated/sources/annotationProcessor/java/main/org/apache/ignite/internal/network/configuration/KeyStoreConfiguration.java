package org.apache.ignite.internal.network.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see KeyStoreConfigurationSchema
 */
public interface KeyStoreConfiguration extends ConfigurationTree<KeyStoreView, KeyStoreChange> {
    /**
     * @see KeyStoreConfigurationSchema#type
     */
    ConfigurationValue<String> type();

    /**
     * @see KeyStoreConfigurationSchema#path
     */
    ConfigurationValue<String> path();

    /**
     * @see KeyStoreConfigurationSchema#password
     */
    ConfigurationValue<String> password();

    @Override
    KeyStoreConfiguration directProxy();
}
