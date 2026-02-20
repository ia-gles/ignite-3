package org.apache.ignite.internal.network.configuration;

/**
 * @see ClusterMembershipConfigurationSchema
 */
public interface ClusterMembershipView {
    /**
     * @see ClusterMembershipConfigurationSchema#membershipSyncIntervalMillis
     */
    int membershipSyncIntervalMillis();

    /**
     * @see ClusterMembershipConfigurationSchema#failurePingIntervalMillis
     */
    int failurePingIntervalMillis();

    /**
     * @see ClusterMembershipConfigurationSchema#scaleCube
     */
    ScaleCubeView scaleCube();
}
