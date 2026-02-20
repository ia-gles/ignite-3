package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;
import java.util.function.Consumer;
import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.network.configuration.SslChange;

/**
 * @see WebhookSinkConfigurationSchema
 */
public interface WebhookSinkChange extends WebhookSinkView, SinkChange, PolymorphicChange {
    /**
     * @see WebhookSinkConfigurationSchema#endpoint
     */
    WebhookSinkChange changeEndpoint(String endpoint);

    /**
     * @see WebhookSinkConfigurationSchema#protocol
     */
    WebhookSinkChange changeProtocol(String protocol);

    /**
     * @see WebhookSinkConfigurationSchema#batchSendFrequencyMillis
     */
    WebhookSinkChange changeBatchSendFrequencyMillis(long batchSendFrequencyMillis);

    /**
     * @see WebhookSinkConfigurationSchema#batchSize
     */
    WebhookSinkChange changeBatchSize(int batchSize);

    /**
     * @see WebhookSinkConfigurationSchema#queueSize
     */
    WebhookSinkChange changeQueueSize(int queueSize);

    /**
     * @see WebhookSinkConfigurationSchema#ssl
     */
    SslChange changeSsl();

    /**
     * @see WebhookSinkConfigurationSchema#ssl
     */
    WebhookSinkChange changeSsl(Consumer<SslChange> ssl);

    /**
     * @see WebhookSinkConfigurationSchema#retryPolicy
     */
    WebhookSinkRetryPolicyChange changeRetryPolicy();

    /**
     * @see WebhookSinkConfigurationSchema#retryPolicy
     */
    WebhookSinkChange changeRetryPolicy(Consumer<WebhookSinkRetryPolicyChange> retryPolicy);
}
