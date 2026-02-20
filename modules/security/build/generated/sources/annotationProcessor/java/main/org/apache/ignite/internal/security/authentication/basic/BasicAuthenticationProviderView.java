package org.apache.ignite.internal.security.authentication.basic;

import org.apache.ignite.configuration.NamedListView;
import org.apache.ignite.internal.security.authentication.configuration.AuthenticationProviderView;

/**
 * @see BasicAuthenticationProviderConfigurationSchema
 */
public interface BasicAuthenticationProviderView extends AuthenticationProviderView {
    /**
     * @see BasicAuthenticationProviderConfigurationSchema#users
     */
    NamedListView<? extends BasicUserView> users();
}
