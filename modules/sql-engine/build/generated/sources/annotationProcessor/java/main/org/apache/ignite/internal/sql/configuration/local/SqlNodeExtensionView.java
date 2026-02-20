package org.apache.ignite.internal.sql.configuration.local;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see SqlNodeExtensionConfigurationSchema
 */
public interface SqlNodeExtensionView extends NodeView {
    /**
     * @see SqlNodeExtensionConfigurationSchema#sql
     */
    SqlLocalView sql();
}
