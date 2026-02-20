package org.apache.ignite.internal.deployunit.configuration;

import java.lang.String;

/**
 * @see DeploymentConfigurationSchema
 */
public interface DeploymentChange extends DeploymentView {
    /**
     * @see DeploymentConfigurationSchema#location
     */
    DeploymentChange changeLocation(String location);

    /**
     * @see DeploymentConfigurationSchema#tempLocation
     */
    DeploymentChange changeTempLocation(String tempLocation);
}
