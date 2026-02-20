package org.apache.ignite.internal.network.configuration;

import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see StaticNodeFinderConfigurationSchema
 */
public interface StaticNodeFinderChange extends StaticNodeFinderView, NodeFinderChange, PolymorphicChange {
    /**
     * @see StaticNodeFinderConfigurationSchema#netClusterNodes
     */
    StaticNodeFinderChange changeNetClusterNodes(String... netClusterNodes);
}
