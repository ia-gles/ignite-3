package org.apache.ignite.internal.network.configuration;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see NodeFinderConfigurationSchema
 */
public interface NodeFinderChange extends NodeFinderView {
    <T extends NodeFinderChange & PolymorphicChange> T convert(Class<T> changeClass);

    NodeFinderChange convert(String polymorphicTypeId);
}
