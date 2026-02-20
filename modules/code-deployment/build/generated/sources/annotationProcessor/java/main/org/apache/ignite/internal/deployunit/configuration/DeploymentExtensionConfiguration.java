package org.apache.ignite.internal.deployunit.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see DeploymentExtensionConfigurationSchema
 */
public interface DeploymentExtensionConfiguration extends NodeConfiguration {
    RootKey<DeploymentExtensionConfiguration, DeploymentExtensionView, DeploymentExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see DeploymentExtensionConfigurationSchema#deployment
     */
    DeploymentConfiguration deployment();

    @Override
    DeploymentExtensionConfiguration directProxy();
}
