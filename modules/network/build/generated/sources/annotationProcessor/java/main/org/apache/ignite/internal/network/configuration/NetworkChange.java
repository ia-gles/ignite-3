package org.apache.ignite.internal.network.configuration;

import java.lang.String;
import java.util.function.Consumer;

/**
 * @see NetworkConfigurationSchema
 */
public interface NetworkChange extends NetworkView {
    /**
     * @see NetworkConfigurationSchema#port
     */
    NetworkChange changePort(int port);

    /**
     * @see NetworkConfigurationSchema#listenAddresses
     */
    NetworkChange changeListenAddresses(String... listenAddresses);

    /**
     * @see NetworkConfigurationSchema#shutdownQuietPeriodMillis
     */
    NetworkChange changeShutdownQuietPeriodMillis(long shutdownQuietPeriodMillis);

    /**
     * @see NetworkConfigurationSchema#shutdownTimeoutMillis
     */
    NetworkChange changeShutdownTimeoutMillis(long shutdownTimeoutMillis);

    /**
     * @see NetworkConfigurationSchema#inbound
     */
    InboundChange changeInbound();

    /**
     * @see NetworkConfigurationSchema#inbound
     */
    NetworkChange changeInbound(Consumer<InboundChange> inbound);

    /**
     * @see NetworkConfigurationSchema#outbound
     */
    OutboundChange changeOutbound();

    /**
     * @see NetworkConfigurationSchema#outbound
     */
    NetworkChange changeOutbound(Consumer<OutboundChange> outbound);

    /**
     * @see NetworkConfigurationSchema#membership
     */
    ClusterMembershipChange changeMembership();

    /**
     * @see NetworkConfigurationSchema#membership
     */
    NetworkChange changeMembership(Consumer<ClusterMembershipChange> membership);

    /**
     * @see NetworkConfigurationSchema#nodeFinder
     */
    NodeFinderChange changeNodeFinder();

    /**
     * @see NetworkConfigurationSchema#nodeFinder
     */
    NetworkChange changeNodeFinder(Consumer<NodeFinderChange> nodeFinder);

    /**
     * @see NetworkConfigurationSchema#ssl
     */
    SslChange changeSsl();

    /**
     * @see NetworkConfigurationSchema#ssl
     */
    NetworkChange changeSsl(Consumer<SslChange> ssl);

    /**
     * @see NetworkConfigurationSchema#fileTransfer
     */
    FileTransferChange changeFileTransfer();

    /**
     * @see NetworkConfigurationSchema#fileTransfer
     */
    NetworkChange changeFileTransfer(Consumer<FileTransferChange> fileTransfer);
}
