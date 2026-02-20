package org.apache.ignite.internal.tx.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see TransactionExtensionConfigurationSchema
 */
public interface TransactionExtensionChange extends TransactionExtensionView, ClusterChange {
    /**
     * @see TransactionExtensionConfigurationSchema#transaction
     */
    TransactionChange changeTransaction();

    /**
     * @see TransactionExtensionConfigurationSchema#transaction
     */
    TransactionExtensionChange changeTransaction(Consumer<TransactionChange> transaction);
}
