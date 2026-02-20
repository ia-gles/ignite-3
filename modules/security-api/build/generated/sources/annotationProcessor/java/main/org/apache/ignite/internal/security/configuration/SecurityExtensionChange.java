package org.apache.ignite.internal.security.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see SecurityExtensionConfigurationSchema
 */
public interface SecurityExtensionChange extends SecurityExtensionView, ClusterChange {
    /**
     * @see SecurityExtensionConfigurationSchema#security
     */
    SecurityChange changeSecurity();

    /**
     * @see SecurityExtensionConfigurationSchema#security
     */
    SecurityExtensionChange changeSecurity(Consumer<SecurityChange> security);
}
