package org.apache.ignite.internal.network.configuration;

import java.util.function.Consumer;

/**
 * @see ClusterMembershipConfigurationSchema
 */
public interface ClusterMembershipChange extends ClusterMembershipView {
    /**
     * @see ClusterMembershipConfigurationSchema#membershipSyncIntervalMillis
     */
    ClusterMembershipChange changeMembershipSyncIntervalMillis(int membershipSyncIntervalMillis);

    /**
     * @see ClusterMembershipConfigurationSchema#failurePingIntervalMillis
     */
    ClusterMembershipChange changeFailurePingIntervalMillis(int failurePingIntervalMillis);

    /**
     * @see ClusterMembershipConfigurationSchema#scaleCube
     */
    ScaleCubeChange changeScaleCube();

    /**
     * @see ClusterMembershipConfigurationSchema#scaleCube
     */
    ClusterMembershipChange changeScaleCube(Consumer<ScaleCubeChange> scaleCube);
}
