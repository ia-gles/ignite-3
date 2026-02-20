package org.apache.ignite.internal.tx.configuration;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see TransactionExtensionConfigurationSchema
 */
public interface TransactionExtensionView extends ClusterView {
    /**
     * @see TransactionExtensionConfigurationSchema#transaction
     */
    TransactionView transaction();
}
