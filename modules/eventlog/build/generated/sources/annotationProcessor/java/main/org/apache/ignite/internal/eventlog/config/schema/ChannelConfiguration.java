package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Boolean;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see ChannelConfigurationSchema
 */
public interface ChannelConfiguration extends ConfigurationTree<ChannelView, ChannelChange> {
    /**
     * @see ChannelConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    /**
     * @see ChannelConfigurationSchema#enabled
     */
    ConfigurationValue<Boolean> enabled();

    /**
     * @see ChannelConfigurationSchema#events
     */
    ConfigurationValue<String[]> events();

    @Override
    ChannelConfiguration directProxy();
}
