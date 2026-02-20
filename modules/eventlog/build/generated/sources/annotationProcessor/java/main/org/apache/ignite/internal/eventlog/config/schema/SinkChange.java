package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see SinkConfigurationSchema
 */
public interface SinkChange extends SinkView {
    /**
     * @see SinkConfigurationSchema#channel
     */
    SinkChange changeChannel(String channel);

    <T extends SinkChange & PolymorphicChange> T convert(Class<T> changeClass);

    SinkChange convert(String polymorphicTypeId);
}
