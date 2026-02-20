package org.apache.ignite.internal.network.configuration;

import java.lang.Override;

/**
 * @see SslConfigurationSchema
 */
public interface SslConfiguration extends AbstractSslConfiguration<SslView, SslChange> {
    @Override
    SslConfiguration directProxy();
}
