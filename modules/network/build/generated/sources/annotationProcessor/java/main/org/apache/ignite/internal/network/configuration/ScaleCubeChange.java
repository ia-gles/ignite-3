package org.apache.ignite.internal.network.configuration;

/**
 * @see ScaleCubeConfigurationSchema
 */
public interface ScaleCubeChange extends ScaleCubeView {
    /**
     * @see ScaleCubeConfigurationSchema#membershipSuspicionMultiplier
     */
    ScaleCubeChange changeMembershipSuspicionMultiplier(int membershipSuspicionMultiplier);

    /**
     * @see ScaleCubeConfigurationSchema#failurePingRequestMembers
     */
    ScaleCubeChange changeFailurePingRequestMembers(int failurePingRequestMembers);

    /**
     * @see ScaleCubeConfigurationSchema#gossipIntervalMillis
     */
    ScaleCubeChange changeGossipIntervalMillis(int gossipIntervalMillis);

    /**
     * @see ScaleCubeConfigurationSchema#gossipRepeatMult
     */
    ScaleCubeChange changeGossipRepeatMult(int gossipRepeatMult);

    /**
     * @see ScaleCubeConfigurationSchema#metadataTimeoutMillis
     */
    ScaleCubeChange changeMetadataTimeoutMillis(int metadataTimeoutMillis);
}
