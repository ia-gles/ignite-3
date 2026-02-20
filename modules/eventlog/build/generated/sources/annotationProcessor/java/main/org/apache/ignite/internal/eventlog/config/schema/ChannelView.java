package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;

/**
 * @see ChannelConfigurationSchema
 */
public interface ChannelView {
    /**
     * @see ChannelConfigurationSchema#name
     */
    String name();

    /**
     * @see ChannelConfigurationSchema#enabled
     */
    boolean enabled();

    /**
     * @see ChannelConfigurationSchema#events
     */
    String[] events();
}
