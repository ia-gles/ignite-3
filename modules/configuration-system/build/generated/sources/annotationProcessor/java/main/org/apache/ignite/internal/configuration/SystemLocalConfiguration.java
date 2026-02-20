package org.apache.ignite.internal.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.configuration.NamedConfigurationTree;
import org.apache.ignite.internal.worker.configuration.CriticalWorkersConfiguration;

/**
 * @see SystemLocalConfigurationSchema
 */
public interface SystemLocalConfiguration extends ConfigurationTree<SystemLocalView, SystemLocalChange> {
    /**
     * @see SystemLocalConfigurationSchema#partitionsBasePath
     */
    ConfigurationValue<String> partitionsBasePath();

    /**
     * @see SystemLocalConfigurationSchema#partitionsLogPath
     */
    ConfigurationValue<String> partitionsLogPath();

    /**
     * @see SystemLocalConfigurationSchema#cmgPath
     */
    ConfigurationValue<String> cmgPath();

    /**
     * @see SystemLocalConfigurationSchema#metastoragePath
     */
    ConfigurationValue<String> metastoragePath();

    /**
     * @see SystemLocalConfigurationSchema#properties
     */
    NamedConfigurationTree<SystemPropertyConfiguration, SystemPropertyView, SystemPropertyChange> properties(
            );

    /**
     * @see SystemLocalConfigurationSchema#criticalWorkers
     */
    CriticalWorkersConfiguration criticalWorkers();

    @Override
    SystemLocalConfiguration directProxy();
}
