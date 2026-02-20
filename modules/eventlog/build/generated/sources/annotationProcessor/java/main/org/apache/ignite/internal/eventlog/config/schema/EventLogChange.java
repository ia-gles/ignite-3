package org.apache.ignite.internal.eventlog.config.schema;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;

/**
 * @see EventLogConfigurationSchema
 */
public interface EventLogChange extends EventLogView {
    /**
     * @see EventLogConfigurationSchema#sinks
     */
    NamedListChange<SinkView, SinkChange> changeSinks();

    /**
     * @see EventLogConfigurationSchema#sinks
     */
    EventLogChange changeSinks(Consumer<NamedListChange<SinkView, SinkChange>> sinks);

    /**
     * @see EventLogConfigurationSchema#channels
     */
    NamedListChange<ChannelView, ChannelChange> changeChannels();

    /**
     * @see EventLogConfigurationSchema#channels
     */
    EventLogChange changeChannels(Consumer<NamedListChange<ChannelView, ChannelChange>> channels);
}
