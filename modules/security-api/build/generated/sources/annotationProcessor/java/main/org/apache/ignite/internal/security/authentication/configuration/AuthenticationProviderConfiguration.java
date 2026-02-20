package org.apache.ignite.internal.security.authentication.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see AuthenticationProviderConfigurationSchema
 */
public interface AuthenticationProviderConfiguration extends ConfigurationTree<AuthenticationProviderView, AuthenticationProviderChange> {
    /**
     * @see AuthenticationProviderConfigurationSchema#type
     */
    ConfigurationValue<String> type();

    /**
     * @see AuthenticationProviderConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    @Override
    AuthenticationProviderConfiguration directProxy();
}
