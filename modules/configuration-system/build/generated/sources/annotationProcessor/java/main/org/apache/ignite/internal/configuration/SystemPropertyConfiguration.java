package org.apache.ignite.internal.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SystemPropertyConfigurationSchema
 */
public interface SystemPropertyConfiguration extends ConfigurationTree<SystemPropertyView, SystemPropertyChange> {
    /**
     * @see SystemPropertyConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    /**
     * @see SystemPropertyConfigurationSchema#propertyValue
     */
    ConfigurationValue<String> propertyValue();

    @Override
    SystemPropertyConfiguration directProxy();
}
