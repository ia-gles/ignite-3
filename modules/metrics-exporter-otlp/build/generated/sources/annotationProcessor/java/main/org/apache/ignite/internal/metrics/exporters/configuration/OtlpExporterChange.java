package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;
import java.util.function.Consumer;
import org.apache.ignite.configuration.NamedListChange;
import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.network.configuration.SslChange;

/**
 * @see OtlpExporterConfigurationSchema
 */
public interface OtlpExporterChange extends OtlpExporterView, ExporterChange, PolymorphicChange {
    /**
     * @see OtlpExporterConfigurationSchema#periodMillis
     */
    OtlpExporterChange changePeriodMillis(long periodMillis);

    /**
     * @see OtlpExporterConfigurationSchema#endpoint
     */
    OtlpExporterChange changeEndpoint(String endpoint);

    /**
     * @see OtlpExporterConfigurationSchema#protocol
     */
    OtlpExporterChange changeProtocol(String protocol);

    /**
     * @see OtlpExporterConfigurationSchema#headers
     */
    NamedListChange<HeadersView, HeadersChange> changeHeaders();

    /**
     * @see OtlpExporterConfigurationSchema#headers
     */
    OtlpExporterChange changeHeaders(Consumer<NamedListChange<HeadersView, HeadersChange>> headers);

    /**
     * @see OtlpExporterConfigurationSchema#ssl
     */
    SslChange changeSsl();

    /**
     * @see OtlpExporterConfigurationSchema#ssl
     */
    OtlpExporterChange changeSsl(Consumer<SslChange> ssl);

    /**
     * @see OtlpExporterConfigurationSchema#compression
     */
    OtlpExporterChange changeCompression(String compression);
}
