package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;

/**
 * @see LogSinkConfigurationSchema
 */
public interface LogSinkView extends SinkView {
    /**
     * @see LogSinkConfigurationSchema#criteria
     */
    String criteria();

    /**
     * @see LogSinkConfigurationSchema#level
     */
    String level();

    /**
     * @see LogSinkConfigurationSchema#format
     */
    String format();
}
