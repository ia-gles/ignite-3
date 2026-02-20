package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see LogSinkConfigurationSchema
 */
public interface LogSinkChange extends LogSinkView, SinkChange, PolymorphicChange {
    /**
     * @see LogSinkConfigurationSchema#criteria
     */
    LogSinkChange changeCriteria(String criteria);

    /**
     * @see LogSinkConfigurationSchema#level
     */
    LogSinkChange changeLevel(String level);

    /**
     * @see LogSinkConfigurationSchema#format
     */
    LogSinkChange changeFormat(String format);
}
