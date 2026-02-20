package org.apache.ignite.internal.network.configuration;

/**
 * @see OutboundConfigurationSchema
 */
public interface OutboundView {
    /**
     * @see OutboundConfigurationSchema#soKeepAlive
     */
    boolean soKeepAlive();

    /**
     * @see OutboundConfigurationSchema#soLinger
     */
    int soLinger();

    /**
     * @see OutboundConfigurationSchema#tcpNoDelay
     */
    boolean tcpNoDelay();
}
