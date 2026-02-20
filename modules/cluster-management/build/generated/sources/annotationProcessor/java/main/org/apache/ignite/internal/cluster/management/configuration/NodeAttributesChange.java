package org.apache.ignite.internal.cluster.management.configuration;

import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;

/**
 * @see NodeAttributesConfigurationSchema
 */
public interface NodeAttributesChange extends NodeAttributesView {
    /**
     * @see NodeAttributesConfigurationSchema#nodeAttributes
     */
    NamedListChange<NodeAttributeView, NodeAttributeChange> changeNodeAttributes();

    /**
     * @see NodeAttributesConfigurationSchema#nodeAttributes
     */
    NodeAttributesChange changeNodeAttributes(
            Consumer<NamedListChange<NodeAttributeView, NodeAttributeChange>> nodeAttributes);
}
