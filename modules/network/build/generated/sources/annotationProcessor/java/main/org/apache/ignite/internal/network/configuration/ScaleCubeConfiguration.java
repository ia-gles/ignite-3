package org.apache.ignite.internal.network.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ScaleCubeConfigurationSchema
 */
public interface ScaleCubeConfiguration extends ConfigurationTree<ScaleCubeView, ScaleCubeChange> {
    /**
     * @see ScaleCubeConfigurationSchema#membershipSuspicionMultiplier
     */
    ConfigurationValue<Integer> membershipSuspicionMultiplier();

    /**
     * @see ScaleCubeConfigurationSchema#failurePingRequestMembers
     */
    ConfigurationValue<Integer> failurePingRequestMembers();

    /**
     * @see ScaleCubeConfigurationSchema#gossipIntervalMillis
     */
    ConfigurationValue<Integer> gossipIntervalMillis();

    /**
     * @see ScaleCubeConfigurationSchema#gossipRepeatMult
     */
    ConfigurationValue<Integer> gossipRepeatMult();

    /**
     * @see ScaleCubeConfigurationSchema#metadataTimeoutMillis
     */
    ConfigurationValue<Integer> metadataTimeoutMillis();

    @Override
    ScaleCubeConfiguration directProxy();
}
