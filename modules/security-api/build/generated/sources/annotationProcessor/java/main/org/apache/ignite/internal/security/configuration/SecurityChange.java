package org.apache.ignite.internal.security.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.security.authentication.configuration.AuthenticationChange;

/**
 * @see SecurityConfigurationSchema
 */
public interface SecurityChange extends SecurityView {
    /**
     * @see SecurityConfigurationSchema#enabled
     */
    SecurityChange changeEnabled(boolean enabled);

    /**
     * @see SecurityConfigurationSchema#authentication
     */
    AuthenticationChange changeAuthentication();

    /**
     * @see SecurityConfigurationSchema#authentication
     */
    SecurityChange changeAuthentication(Consumer<AuthenticationChange> authentication);
}
