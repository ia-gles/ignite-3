package org.apache.ignite.internal.security.authentication.configuration;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see AuthenticationProviderConfigurationSchema
 */
public interface AuthenticationProviderChange extends AuthenticationProviderView {
    <T extends AuthenticationProviderChange & PolymorphicChange> T convert(Class<T> changeClass);

    AuthenticationProviderChange convert(String polymorphicTypeId);
}
