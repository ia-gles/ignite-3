package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.String;
import org.apache.ignite.internal.network.configuration.SslView;

/**
 * @see WebhookSinkConfigurationSchema
 */
public interface WebhookSinkView extends SinkView {
    /**
     * @see WebhookSinkConfigurationSchema#endpoint
     */
    String endpoint();

    /**
     * @see WebhookSinkConfigurationSchema#protocol
     */
    String protocol();

    /**
     * @see WebhookSinkConfigurationSchema#batchSendFrequencyMillis
     */
    long batchSendFrequencyMillis();

    /**
     * @see WebhookSinkConfigurationSchema#batchSize
     */
    int batchSize();

    /**
     * @see WebhookSinkConfigurationSchema#queueSize
     */
    int queueSize();

    /**
     * @see WebhookSinkConfigurationSchema#ssl
     */
    SslView ssl();

    /**
     * @see WebhookSinkConfigurationSchema#retryPolicy
     */
    WebhookSinkRetryPolicyView retryPolicy();
}
