package org.apache.ignite.internal.failure.handlers.configuration;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see FailureHandlerConfigurationSchema
 */
public interface FailureHandlerChange extends FailureHandlerView {
    /**
     * @see FailureHandlerConfigurationSchema#ignoredFailureTypes
     */
    FailureHandlerChange changeIgnoredFailureTypes(String... ignoredFailureTypes);

    <T extends FailureHandlerChange & PolymorphicChange> T convert(Class<T> changeClass);

    FailureHandlerChange convert(String polymorphicTypeId);
}
