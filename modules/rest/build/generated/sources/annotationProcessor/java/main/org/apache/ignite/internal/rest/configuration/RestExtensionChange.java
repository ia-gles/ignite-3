package org.apache.ignite.internal.rest.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see RestExtensionConfigurationSchema
 */
public interface RestExtensionChange extends RestExtensionView, NodeChange {
    /**
     * @see RestExtensionConfigurationSchema#rest
     */
    RestChange changeRest();

    /**
     * @see RestExtensionConfigurationSchema#rest
     */
    RestExtensionChange changeRest(Consumer<RestChange> rest);
}
