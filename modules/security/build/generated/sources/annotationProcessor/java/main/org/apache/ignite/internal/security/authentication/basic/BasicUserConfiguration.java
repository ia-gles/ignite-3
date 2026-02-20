package org.apache.ignite.internal.security.authentication.basic;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see BasicUserConfigurationSchema
 */
public interface BasicUserConfiguration extends ConfigurationTree<BasicUserView, BasicUserChange> {
    /**
     * @see BasicUserConfigurationSchema#username
     */
    ConfigurationValue<String> username();

    /**
     * @see BasicUserConfigurationSchema#password
     */
    ConfigurationValue<String> password();

    @Override
    BasicUserConfiguration directProxy();
}
