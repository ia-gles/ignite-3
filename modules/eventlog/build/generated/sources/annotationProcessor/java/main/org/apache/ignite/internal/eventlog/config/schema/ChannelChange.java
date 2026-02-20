package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;

/**
 * @see ChannelConfigurationSchema
 */
public interface ChannelChange extends ChannelView {
    /**
     * @see ChannelConfigurationSchema#enabled
     */
    ChannelChange changeEnabled(boolean enabled);

    /**
     * @see ChannelConfigurationSchema#events
     */
    ChannelChange changeEvents(String... events);
}
