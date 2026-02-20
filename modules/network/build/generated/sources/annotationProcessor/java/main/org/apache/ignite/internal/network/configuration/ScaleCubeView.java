package org.apache.ignite.internal.network.configuration;

/**
 * @see ScaleCubeConfigurationSchema
 */
public interface ScaleCubeView {
    /**
     * @see ScaleCubeConfigurationSchema#membershipSuspicionMultiplier
     */
    int membershipSuspicionMultiplier();

    /**
     * @see ScaleCubeConfigurationSchema#failurePingRequestMembers
     */
    int failurePingRequestMembers();

    /**
     * @see ScaleCubeConfigurationSchema#gossipIntervalMillis
     */
    int gossipIntervalMillis();

    /**
     * @see ScaleCubeConfigurationSchema#gossipRepeatMult
     */
    int gossipRepeatMult();

    /**
     * @see ScaleCubeConfigurationSchema#metadataTimeoutMillis
     */
    int metadataTimeoutMillis();
}
