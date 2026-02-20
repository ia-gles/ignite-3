package org.apache.ignite.internal.security.authentication.basic;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;
import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.security.authentication.configuration.AuthenticationProviderChange;

/**
 * @see BasicAuthenticationProviderConfigurationSchema
 */
public interface BasicAuthenticationProviderChange extends BasicAuthenticationProviderView, AuthenticationProviderChange, PolymorphicChange {
    /**
     * @see BasicAuthenticationProviderConfigurationSchema#users
     */
    NamedListChange<BasicUserView, BasicUserChange> changeUsers();

    /**
     * @see BasicAuthenticationProviderConfigurationSchema#users
     */
    BasicAuthenticationProviderChange changeUsers(
            Consumer<NamedListChange<BasicUserView, BasicUserChange>> users);
}
