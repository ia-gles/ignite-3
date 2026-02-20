package org.apache.ignite.internal.security.configuration;

import java.lang.Boolean;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.security.authentication.configuration.AuthenticationConfiguration;

/**
 * @see SecurityConfigurationSchema
 */
public interface SecurityConfiguration extends ConfigurationTree<SecurityView, SecurityChange> {
    /**
     * @see SecurityConfigurationSchema#enabled
     */
    ConfigurationValue<Boolean> enabled();

    /**
     * @see SecurityConfigurationSchema#authentication
     */
    AuthenticationConfiguration authentication();

    @Override
    SecurityConfiguration directProxy();
}
