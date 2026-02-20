package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;

/**
 * @see SinkConfigurationSchema
 */
public interface SinkView {
    /**
     * @see SinkConfigurationSchema#type
     */
    String type();

    /**
     * @see SinkConfigurationSchema#name
     */
    String name();

    /**
     * @see SinkConfigurationSchema#channel
     */
    String channel();
}
