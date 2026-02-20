package org.apache.ignite.internal.cluster.management.configuration;

import org.apache.ignite.configuration.NamedListView;

/**
 * @see NodeAttributesConfigurationSchema
 */
public interface NodeAttributesView {
    /**
     * @see NodeAttributesConfigurationSchema#nodeAttributes
     */
    NamedListView<? extends NodeAttributeView> nodeAttributes();
}
