package org.apache.ignite.internal.security.configuration;

import org.apache.ignite.internal.security.authentication.configuration.AuthenticationView;

/**
 * @see SecurityConfigurationSchema
 */
public interface SecurityView {
    /**
     * @see SecurityConfigurationSchema#enabled
     */
    boolean enabled();

    /**
     * @see SecurityConfigurationSchema#authentication
     */
    AuthenticationView authentication();
}
