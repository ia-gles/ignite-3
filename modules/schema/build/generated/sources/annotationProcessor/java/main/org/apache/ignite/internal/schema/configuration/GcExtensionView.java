package org.apache.ignite.internal.schema.configuration;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see GcExtensionConfigurationSchema
 */
public interface GcExtensionView extends ClusterView {
    /**
     * @see GcExtensionConfigurationSchema#gc
     */
    GcView gc();
}
