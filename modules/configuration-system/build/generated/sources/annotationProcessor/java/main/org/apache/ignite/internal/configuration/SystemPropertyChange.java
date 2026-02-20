package org.apache.ignite.internal.configuration;

import java.lang.String;

/**
 * @see SystemPropertyConfigurationSchema
 */
public interface SystemPropertyChange extends SystemPropertyView {
    /**
     * @see SystemPropertyConfigurationSchema#propertyValue
     */
    SystemPropertyChange changePropertyValue(String propertyValue);
}
