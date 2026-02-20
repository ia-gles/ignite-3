package org.apache.ignite.internal.schema.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see GcExtensionConfigurationSchema
 */
public interface GcExtensionChange extends GcExtensionView, ClusterChange {
    /**
     * @see GcExtensionConfigurationSchema#gc
     */
    GcChange changeGc();

    /**
     * @see GcExtensionConfigurationSchema#gc
     */
    GcExtensionChange changeGc(Consumer<GcChange> gc);
}
