package org.apache.ignite.internal.eventlog.config.schema;

/**
 * @see WebhookSinkRetryPolicyConfigurationSchema
 */
public interface WebhookSinkRetryPolicyChange extends WebhookSinkRetryPolicyView {
    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxAttempts
     */
    WebhookSinkRetryPolicyChange changeMaxAttempts(int maxAttempts);

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#initBackoffMillis
     */
    WebhookSinkRetryPolicyChange changeInitBackoffMillis(long initBackoffMillis);

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxBackoffMillis
     */
    WebhookSinkRetryPolicyChange changeMaxBackoffMillis(long maxBackoffMillis);

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#backoffMultiplier
     */
    WebhookSinkRetryPolicyChange changeBackoffMultiplier(long backoffMultiplier);
}
