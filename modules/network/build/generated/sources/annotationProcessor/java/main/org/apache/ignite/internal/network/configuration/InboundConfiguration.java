package org.apache.ignite.internal.network.configuration;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see InboundConfigurationSchema
 */
public interface InboundConfiguration extends ConfigurationTree<InboundView, InboundChange> {
    /**
     * @see InboundConfigurationSchema#soBacklog
     */
    ConfigurationValue<Integer> soBacklog();

    /**
     * @see InboundConfigurationSchema#soReuseAddr
     */
    ConfigurationValue<Boolean> soReuseAddr();

    /**
     * @see InboundConfigurationSchema#soKeepAlive
     */
    ConfigurationValue<Boolean> soKeepAlive();

    /**
     * @see InboundConfigurationSchema#soLinger
     */
    ConfigurationValue<Integer> soLinger();

    /**
     * @see InboundConfigurationSchema#tcpNoDelay
     */
    ConfigurationValue<Boolean> tcpNoDelay();

    @Override
    InboundConfiguration directProxy();
}
