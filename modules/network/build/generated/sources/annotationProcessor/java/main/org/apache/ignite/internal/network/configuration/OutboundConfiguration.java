package org.apache.ignite.internal.network.configuration;

import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see OutboundConfigurationSchema
 */
public interface OutboundConfiguration extends ConfigurationTree<OutboundView, OutboundChange> {
    /**
     * @see OutboundConfigurationSchema#soKeepAlive
     */
    ConfigurationValue<Boolean> soKeepAlive();

    /**
     * @see OutboundConfigurationSchema#soLinger
     */
    ConfigurationValue<Integer> soLinger();

    /**
     * @see OutboundConfigurationSchema#tcpNoDelay
     */
    ConfigurationValue<Boolean> tcpNoDelay();

    @Override
    OutboundConfiguration directProxy();
}
