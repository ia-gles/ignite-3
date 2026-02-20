package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;
import org.apache.ignite.configuration.NamedListView;
import org.apache.ignite.internal.network.configuration.SslView;

/**
 * @see OtlpExporterConfigurationSchema
 */
public interface OtlpExporterView extends ExporterView {
    /**
     * @see OtlpExporterConfigurationSchema#periodMillis
     */
    long periodMillis();

    /**
     * @see OtlpExporterConfigurationSchema#endpoint
     */
    String endpoint();

    /**
     * @see OtlpExporterConfigurationSchema#protocol
     */
    String protocol();

    /**
     * @see OtlpExporterConfigurationSchema#headers
     */
    NamedListView<? extends HeadersView> headers();

    /**
     * @see OtlpExporterConfigurationSchema#ssl
     */
    SslView ssl();

    /**
     * @see OtlpExporterConfigurationSchema#compression
     */
    String compression();
}
