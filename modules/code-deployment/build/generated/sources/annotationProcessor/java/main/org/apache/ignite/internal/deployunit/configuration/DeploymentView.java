package org.apache.ignite.internal.deployunit.configuration;

import java.lang.String;

/**
 * @see DeploymentConfigurationSchema
 */
public interface DeploymentView {
    /**
     * @see DeploymentConfigurationSchema#location
     */
    String location();

    /**
     * @see DeploymentConfigurationSchema#tempLocation
     */
    String tempLocation();
}
