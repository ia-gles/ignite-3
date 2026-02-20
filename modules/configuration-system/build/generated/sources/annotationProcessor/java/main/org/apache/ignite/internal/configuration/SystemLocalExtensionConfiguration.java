package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;
import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersConfiguration;

/**
 * @see SystemLocalExtensionConfigurationSchema
 */
public interface SystemLocalExtensionConfiguration extends NodeConfiguration {
    RootKey<SystemLocalExtensionConfiguration, SystemLocalExtensionView, SystemLocalExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see SystemLocalExtensionConfigurationSchema#system
     */
    SystemLocalConfiguration system();

    /**
     * @see SystemLocalExtensionConfigurationSchema#criticalWorkers
     */
    @Deprecated
    CriticalWorkersConfiguration criticalWorkers();

    @Override
    SystemLocalExtensionConfiguration directProxy();
}
