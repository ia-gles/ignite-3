package org.apache.ignite.internal.deployunit.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see DeploymentExtensionConfigurationSchema
 */
public interface DeploymentExtensionChange extends DeploymentExtensionView, NodeChange {
    /**
     * @see DeploymentExtensionConfigurationSchema#deployment
     */
    DeploymentChange changeDeployment();

    /**
     * @see DeploymentExtensionConfigurationSchema#deployment
     */
    DeploymentExtensionChange changeDeployment(Consumer<DeploymentChange> deployment);
}
