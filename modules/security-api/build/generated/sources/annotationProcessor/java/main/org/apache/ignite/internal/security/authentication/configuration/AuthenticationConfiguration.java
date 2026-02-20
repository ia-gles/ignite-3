package org.apache.ignite.internal.security.authentication.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.NamedConfigurationTree;

/**
 * @see AuthenticationConfigurationSchema
 */
public interface AuthenticationConfiguration extends ConfigurationTree<AuthenticationView, AuthenticationChange> {
    /**
     * @see AuthenticationConfigurationSchema#providers
     */
    NamedConfigurationTree<AuthenticationProviderConfiguration, AuthenticationProviderView, AuthenticationProviderChange> providers(
            );

    @Override
    AuthenticationConfiguration directProxy();
}
