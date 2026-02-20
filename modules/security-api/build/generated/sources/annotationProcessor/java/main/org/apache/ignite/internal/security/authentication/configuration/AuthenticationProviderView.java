package org.apache.ignite.internal.security.authentication.configuration;

import java.lang.String;

/**
 * @see AuthenticationProviderConfigurationSchema
 */
public interface AuthenticationProviderView {
    /**
     * @see AuthenticationProviderConfigurationSchema#type
     */
    String type();

    /**
     * @see AuthenticationProviderConfigurationSchema#name
     */
    String name();
}
