package org.apache.ignite.internal.network.configuration;

/**
 * @see InboundConfigurationSchema
 */
public interface InboundView {
    /**
     * @see InboundConfigurationSchema#soBacklog
     */
    int soBacklog();

    /**
     * @see InboundConfigurationSchema#soReuseAddr
     */
    boolean soReuseAddr();

    /**
     * @see InboundConfigurationSchema#soKeepAlive
     */
    boolean soKeepAlive();

    /**
     * @see InboundConfigurationSchema#soLinger
     */
    int soLinger();

    /**
     * @see InboundConfigurationSchema#tcpNoDelay
     */
    boolean tcpNoDelay();
}
