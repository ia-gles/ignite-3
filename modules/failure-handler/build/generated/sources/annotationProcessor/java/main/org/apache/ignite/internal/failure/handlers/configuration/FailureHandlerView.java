package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.String;

/**
 * @see FailureHandlerConfigurationSchema
 */
public interface FailureHandlerView {
    /**
     * @see FailureHandlerConfigurationSchema#type
     */
    String type();

    /**
     * @see FailureHandlerConfigurationSchema#ignoredFailureTypes
     */
    String[] ignoredFailureTypes();
}
