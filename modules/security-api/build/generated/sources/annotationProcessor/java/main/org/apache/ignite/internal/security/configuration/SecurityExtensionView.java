package org.apache.ignite.internal.security.configuration;

import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see SecurityExtensionConfigurationSchema
 */
public interface SecurityExtensionView extends ClusterView {
    /**
     * @see SecurityExtensionConfigurationSchema#security
     */
    SecurityView security();
}
