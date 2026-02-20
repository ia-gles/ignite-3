package org.apache.ignite.internal.eventlog.config.schema;

import org.apache.ignite.configuration.NamedListView;

/**
 * @see EventLogConfigurationSchema
 */
public interface EventLogView {
    /**
     * @see EventLogConfigurationSchema#sinks
     */
    NamedListView<? extends SinkView> sinks();

    /**
     * @see EventLogConfigurationSchema#channels
     */
    NamedListView<? extends ChannelView> channels();
}
