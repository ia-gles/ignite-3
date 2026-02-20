package org.apache.ignite.internal.metrics.exporters.configuration;

import java.lang.String;

/**
 * @see HeadersConfigurationSchema
 */
public interface HeadersView {
    /**
     * @see HeadersConfigurationSchema#name
     */
    String name();

    /**
     * @see HeadersConfigurationSchema#header
     */
    String header();
}
