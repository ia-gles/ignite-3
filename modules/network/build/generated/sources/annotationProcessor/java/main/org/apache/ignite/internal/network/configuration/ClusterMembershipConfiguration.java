package org.apache.ignite.internal.network.configuration;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ClusterMembershipConfigurationSchema
 */
public interface ClusterMembershipConfiguration extends ConfigurationTree<ClusterMembershipView, ClusterMembershipChange> {
    /**
     * @see ClusterMembershipConfigurationSchema#membershipSyncIntervalMillis
     */
    ConfigurationValue<Integer> membershipSyncIntervalMillis();

    /**
     * @see ClusterMembershipConfigurationSchema#failurePingIntervalMillis
     */
    ConfigurationValue<Integer> failurePingIntervalMillis();

    /**
     * @see ClusterMembershipConfigurationSchema#scaleCube
     */
    ScaleCubeConfiguration scaleCube();

    @Override
    ClusterMembershipConfiguration directProxy();
}
