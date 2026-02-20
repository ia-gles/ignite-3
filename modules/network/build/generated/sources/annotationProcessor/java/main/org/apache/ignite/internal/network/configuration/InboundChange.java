package org.apache.ignite.internal.network.configuration;

/**
 * @see InboundConfigurationSchema
 */
public interface InboundChange extends InboundView {
    /**
     * @see InboundConfigurationSchema#soBacklog
     */
    InboundChange changeSoBacklog(int soBacklog);

    /**
     * @see InboundConfigurationSchema#soReuseAddr
     */
    InboundChange changeSoReuseAddr(boolean soReuseAddr);

    /**
     * @see InboundConfigurationSchema#soKeepAlive
     */
    InboundChange changeSoKeepAlive(boolean soKeepAlive);

    /**
     * @see InboundConfigurationSchema#soLinger
     */
    InboundChange changeSoLinger(int soLinger);

    /**
     * @see InboundConfigurationSchema#tcpNoDelay
     */
    InboundChange changeTcpNoDelay(boolean tcpNoDelay);
}
