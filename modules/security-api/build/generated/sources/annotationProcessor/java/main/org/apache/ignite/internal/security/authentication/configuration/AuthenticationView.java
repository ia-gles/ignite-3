package org.apache.ignite.internal.security.authentication.configuration;

import org.apache.ignite.configuration.NamedListView;

/**
 * @see AuthenticationConfigurationSchema
 */
public interface AuthenticationView {
    /**
     * @see AuthenticationConfigurationSchema#providers
     */
    NamedListView<? extends AuthenticationProviderView> providers();
}
