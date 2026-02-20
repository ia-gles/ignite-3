package org.apache.ignite.internal.eventlog.config.schema;

/**
 * @see WebhookSinkRetryPolicyConfigurationSchema
 */
public interface WebhookSinkRetryPolicyView {
    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxAttempts
     */
    int maxAttempts();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#initBackoffMillis
     */
    long initBackoffMillis();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxBackoffMillis
     */
    long maxBackoffMillis();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#backoffMultiplier
     */
    long backoffMultiplier();
}
