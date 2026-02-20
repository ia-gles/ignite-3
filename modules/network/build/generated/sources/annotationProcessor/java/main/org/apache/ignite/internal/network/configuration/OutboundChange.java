package org.apache.ignite.internal.network.configuration;

/**
 * @see OutboundConfigurationSchema
 */
public interface OutboundChange extends OutboundView {
    /**
     * @see OutboundConfigurationSchema#soKeepAlive
     */
    OutboundChange changeSoKeepAlive(boolean soKeepAlive);

    /**
     * @see OutboundConfigurationSchema#soLinger
     */
    OutboundChange changeSoLinger(int soLinger);

    /**
     * @see OutboundConfigurationSchema#tcpNoDelay
     */
    OutboundChange changeTcpNoDelay(boolean tcpNoDelay);
}
