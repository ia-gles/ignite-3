package org.apache.ignite.internal.network.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see NodeFinderConfigurationSchema
 */
public interface NodeFinderConfiguration extends ConfigurationTree<NodeFinderView, NodeFinderChange> {
    /**
     * @see NodeFinderConfigurationSchema#type
     */
    ConfigurationValue<String> type();

    @Override
    NodeFinderConfiguration directProxy();
}
