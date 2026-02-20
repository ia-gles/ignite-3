package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.configuration.NamedConfigurationTree;
import org.apache.ignite.internal.network.configuration.SslConfiguration;

/**
 * @see OtlpExporterConfigurationSchema
 */
public interface OtlpExporterConfiguration extends ExporterConfiguration {
    /**
     * @see OtlpExporterConfigurationSchema#periodMillis
     */
    ConfigurationValue<Long> periodMillis();

    /**
     * @see OtlpExporterConfigurationSchema#endpoint
     */
    ConfigurationValue<String> endpoint();

    /**
     * @see OtlpExporterConfigurationSchema#protocol
     */
    ConfigurationValue<String> protocol();

    /**
     * @see OtlpExporterConfigurationSchema#headers
     */
    NamedConfigurationTree<HeadersConfiguration, HeadersView, HeadersChange> headers();

    /**
     * @see OtlpExporterConfigurationSchema#ssl
     */
    SslConfiguration ssl();

    /**
     * @see OtlpExporterConfigurationSchema#compression
     */
    ConfigurationValue<String> compression();

    @Override
    OtlpExporterConfiguration directProxy();
}
