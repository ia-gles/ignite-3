package org.apache.ignite.internal.deployunit.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see DeploymentConfigurationSchema
 */
public interface DeploymentConfiguration extends ConfigurationTree<DeploymentView, DeploymentChange> {
    /**
     * @see DeploymentConfigurationSchema#location
     */
    ConfigurationValue<String> location();

    /**
     * @see DeploymentConfigurationSchema#tempLocation
     */
    ConfigurationValue<String> tempLocation();

    @Override
    DeploymentConfiguration directProxy();
}
