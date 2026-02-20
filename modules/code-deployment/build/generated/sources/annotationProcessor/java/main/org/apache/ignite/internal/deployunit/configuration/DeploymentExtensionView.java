package org.apache.ignite.internal.deployunit.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see DeploymentExtensionConfigurationSchema
 */
public interface DeploymentExtensionView extends NodeView {
    /**
     * @see DeploymentExtensionConfigurationSchema#deployment
     */
    DeploymentView deployment();
}
