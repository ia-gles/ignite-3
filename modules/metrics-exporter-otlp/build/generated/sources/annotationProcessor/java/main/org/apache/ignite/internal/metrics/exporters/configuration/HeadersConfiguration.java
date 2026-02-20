package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see HeadersConfigurationSchema
 */
public interface HeadersConfiguration extends ConfigurationTree<HeadersView, HeadersChange> {
    /**
     * @see HeadersConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    /**
     * @see HeadersConfigurationSchema#header
     */
    ConfigurationValue<String> header();

    @Override
    HeadersConfiguration directProxy();
}
