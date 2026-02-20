package org.apache.ignite.internal.eventlog.config.schema;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see WebhookSinkRetryPolicyConfigurationSchema
 */
public interface WebhookSinkRetryPolicyConfiguration extends ConfigurationTree<WebhookSinkRetryPolicyView, WebhookSinkRetryPolicyChange> {
    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxAttempts
     */
    ConfigurationValue<Integer> maxAttempts();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#initBackoffMillis
     */
    ConfigurationValue<Long> initBackoffMillis();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#maxBackoffMillis
     */
    ConfigurationValue<Long> maxBackoffMillis();

    /**
     * @see WebhookSinkRetryPolicyConfigurationSchema#backoffMultiplier
     */
    ConfigurationValue<Long> backoffMultiplier();

    @Override
    WebhookSinkRetryPolicyConfiguration directProxy();
}
