package org.apache.ignite.internal.security.authentication.basic;

import java.lang.Override;
import org.apache.ignite.configuration.NamedConfigurationTree;
import org.apache.ignite.internal.security.authentication.configuration.AuthenticationProviderConfiguration;

/**
 * @see BasicAuthenticationProviderConfigurationSchema
 */
public interface BasicAuthenticationProviderConfiguration extends AuthenticationProviderConfiguration {
    /**
     * @see BasicAuthenticationProviderConfigurationSchema#users
     */
    NamedConfigurationTree<BasicUserConfiguration, BasicUserView, BasicUserChange> users();

    @Override
    BasicAuthenticationProviderConfiguration directProxy();
}
