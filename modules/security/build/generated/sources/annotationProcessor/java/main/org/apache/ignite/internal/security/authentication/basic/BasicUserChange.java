package org.apache.ignite.internal.security.authentication.basic;

import java.lang.String;

/**
 * @see BasicUserConfigurationSchema
 */
public interface BasicUserChange extends BasicUserView {
    /**
     * @see BasicUserConfigurationSchema#password
     */
    BasicUserChange changePassword(String password);
}
