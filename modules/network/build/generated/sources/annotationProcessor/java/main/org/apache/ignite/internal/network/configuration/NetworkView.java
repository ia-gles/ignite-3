package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see NetworkConfigurationSchema
 */
public interface NetworkView {
    /**
     * @see NetworkConfigurationSchema#port
     */
    int port();

    /**
     * @see NetworkConfigurationSchema#listenAddresses
     */
    String[] listenAddresses();

    /**
     * @see NetworkConfigurationSchema#shutdownQuietPeriodMillis
     */
    long shutdownQuietPeriodMillis();

    /**
     * @see NetworkConfigurationSchema#shutdownTimeoutMillis
     */
    long shutdownTimeoutMillis();

    /**
     * @see NetworkConfigurationSchema#inbound
     */
    InboundView inbound();

    /**
     * @see NetworkConfigurationSchema#outbound
     */
    OutboundView outbound();

    /**
     * @see NetworkConfigurationSchema#membership
     */
    ClusterMembershipView membership();

    /**
     * @see NetworkConfigurationSchema#nodeFinder
     */
    NodeFinderView nodeFinder();

    /**
     * @see NetworkConfigurationSchema#ssl
     */
    SslView ssl();

    /**
     * @see NetworkConfigurationSchema#fileTransfer
     */
    FileTransferView fileTransfer();
}
