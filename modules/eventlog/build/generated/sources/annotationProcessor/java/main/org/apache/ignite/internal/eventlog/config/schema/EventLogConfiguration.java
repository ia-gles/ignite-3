package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.NamedConfigurationTree;

/**
 * @see EventLogConfigurationSchema
 */
public interface EventLogConfiguration extends ConfigurationTree<EventLogView, EventLogChange> {
    /**
     * @see EventLogConfigurationSchema#sinks
     */
    NamedConfigurationTree<SinkConfiguration, SinkView, SinkChange> sinks();

    /**
     * @see EventLogConfigurationSchema#channels
     */
    NamedConfigurationTree<ChannelConfiguration, ChannelView, ChannelChange> channels();

    @Override
    EventLogConfiguration directProxy();
}
