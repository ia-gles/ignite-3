package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.network.configuration.SslConfiguration;

/**
 * @see WebhookSinkConfigurationSchema
 */
public interface WebhookSinkConfiguration extends SinkConfiguration {
    /**
     * @see WebhookSinkConfigurationSchema#endpoint
     */
    ConfigurationValue<String> endpoint();

    /**
     * @see WebhookSinkConfigurationSchema#protocol
     */
    ConfigurationValue<String> protocol();

    /**
     * @see WebhookSinkConfigurationSchema#batchSendFrequencyMillis
     */
    ConfigurationValue<Long> batchSendFrequencyMillis();

    /**
     * @see WebhookSinkConfigurationSchema#batchSize
     */
    ConfigurationValue<Integer> batchSize();

    /**
     * @see WebhookSinkConfigurationSchema#queueSize
     */
    ConfigurationValue<Integer> queueSize();

    /**
     * @see WebhookSinkConfigurationSchema#ssl
     */
    SslConfiguration ssl();

    /**
     * @see WebhookSinkConfigurationSchema#retryPolicy
     */
    WebhookSinkRetryPolicyConfiguration retryPolicy();

    @Override
    WebhookSinkConfiguration directProxy();
}
