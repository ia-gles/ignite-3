package org.apache.ignite.internal.network.configuration;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see NetworkConfigurationSchema
 */
public interface NetworkConfiguration extends ConfigurationTree<NetworkView, NetworkChange> {
    /**
     * @see NetworkConfigurationSchema#port
     */
    ConfigurationValue<Integer> port();

    /**
     * @see NetworkConfigurationSchema#listenAddresses
     */
    ConfigurationValue<String[]> listenAddresses();

    /**
     * @see NetworkConfigurationSchema#shutdownQuietPeriodMillis
     */
    ConfigurationValue<Long> shutdownQuietPeriodMillis();

    /**
     * @see NetworkConfigurationSchema#shutdownTimeoutMillis
     */
    ConfigurationValue<Long> shutdownTimeoutMillis();

    /**
     * @see NetworkConfigurationSchema#inbound
     */
    InboundConfiguration inbound();

    /**
     * @see NetworkConfigurationSchema#outbound
     */
    OutboundConfiguration outbound();

    /**
     * @see NetworkConfigurationSchema#membership
     */
    ClusterMembershipConfiguration membership();

    /**
     * @see NetworkConfigurationSchema#nodeFinder
     */
    NodeFinderConfiguration nodeFinder();

    /**
     * @see NetworkConfigurationSchema#ssl
     */
    SslConfiguration ssl();

    /**
     * @see NetworkConfigurationSchema#fileTransfer
     */
    FileTransferConfiguration fileTransfer();

    @Override
    NetworkConfiguration directProxy();
}
