package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;

/**
 * @see HeadersConfigurationSchema
 */
public interface HeadersChange extends HeadersView {
    /**
     * @see HeadersConfigurationSchema#header
     */
    HeadersChange changeHeader(String header);
}
