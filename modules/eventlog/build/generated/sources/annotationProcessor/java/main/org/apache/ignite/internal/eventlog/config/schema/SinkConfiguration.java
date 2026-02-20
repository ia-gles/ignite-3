package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see SinkConfigurationSchema
 */
public interface SinkConfiguration extends ConfigurationTree<SinkView, SinkChange> {
    /**
     * @see SinkConfigurationSchema#type
     */
    ConfigurationValue<String> type();

    /**
     * @see SinkConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    /**
     * @see SinkConfigurationSchema#channel
     */
    ConfigurationValue<String> channel();

    @Override
    SinkConfiguration directProxy();
}
