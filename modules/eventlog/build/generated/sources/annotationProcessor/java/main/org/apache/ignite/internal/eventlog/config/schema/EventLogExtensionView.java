package org.apache.ignite.internal.eventlog.config.schema;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see EventLogExtensionConfigurationSchema
 */
public interface EventLogExtensionView extends ClusterView {
    /**
     * @see EventLogExtensionConfigurationSchema#eventlog
     */
    EventLogView eventlog();
}
