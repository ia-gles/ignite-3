package org.apache.ignite.internal.eventlog.config.schema;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see EventLogExtensionConfigurationSchema
 */
public interface EventLogExtensionChange extends EventLogExtensionView, ClusterChange {
    /**
     * @see EventLogExtensionConfigurationSchema#eventlog
     */
    EventLogChange changeEventlog();

    /**
     * @see EventLogExtensionConfigurationSchema#eventlog
     */
    EventLogExtensionChange changeEventlog(Consumer<EventLogChange> eventlog);
}
