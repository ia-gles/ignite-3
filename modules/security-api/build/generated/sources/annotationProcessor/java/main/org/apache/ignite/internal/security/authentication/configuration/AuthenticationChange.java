package org.apache.ignite.internal.security.authentication.configuration;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;

/**
 * @see AuthenticationConfigurationSchema
 */
public interface AuthenticationChange extends AuthenticationView {
    /**
     * @see AuthenticationConfigurationSchema#providers
     */
    NamedListChange<AuthenticationProviderView, AuthenticationProviderChange> changeProviders();

    /**
     * @see AuthenticationConfigurationSchema#providers
     */
    AuthenticationChange changeProviders(
            Consumer<NamedListChange<AuthenticationProviderView, AuthenticationProviderChange>> providers);
}
