package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see StaticNodeFinderConfigurationSchema
 */
public interface StaticNodeFinderView extends NodeFinderView {
    /**
     * @see StaticNodeFinderConfigurationSchema#netClusterNodes
     */
    String[] netClusterNodes();
}
