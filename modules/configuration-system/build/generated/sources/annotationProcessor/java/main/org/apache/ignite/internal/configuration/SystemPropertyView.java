package org.apache.ignite.internal.configuration;

import java.lang.String;

/**
 * @see SystemPropertyConfigurationSchema
 */
public interface SystemPropertyView {
    /**
     * @see SystemPropertyConfigurationSchema#name
     */
    String name();

    /**
     * @see SystemPropertyConfigurationSchema#propertyValue
     */
    String propertyValue();
}
