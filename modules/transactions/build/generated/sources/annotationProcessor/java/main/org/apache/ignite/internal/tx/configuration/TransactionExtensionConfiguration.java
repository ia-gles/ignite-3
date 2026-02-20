package org.apache.ignite.internal.tx.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see TransactionExtensionConfigurationSchema
 */
public interface TransactionExtensionConfiguration extends ClusterConfiguration {
    RootKey<TransactionExtensionConfiguration, TransactionExtensionView, TransactionExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see TransactionExtensionConfigurationSchema#transaction
     */
    TransactionConfiguration transaction();

    @Override
    TransactionExtensionConfiguration directProxy();
}
