package org.apache.ignite.internal.security.authentication.basic;

import java.lang.String;

/**
 * @see BasicUserConfigurationSchema
 */
public interface BasicUserView {
    /**
     * @see BasicUserConfigurationSchema#username
     */
    String username();

    /**
     * @see BasicUserConfigurationSchema#password
     */
    String password();
}
