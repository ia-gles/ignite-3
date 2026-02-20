package org.apache.ignite.internal.network.configuration;

import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see MulticastNodeFinderConfigurationSchema
 */
public interface MulticastNodeFinderChange extends MulticastNodeFinderView, NodeFinderChange, PolymorphicChange {
    /**
     * @see MulticastNodeFinderConfigurationSchema#group
     */
    MulticastNodeFinderChange changeGroup(String group);

    /**
     * @see MulticastNodeFinderConfigurationSchema#port
     */
    MulticastNodeFinderChange changePort(int port);

    /**
     * @see MulticastNodeFinderConfigurationSchema#resultWaitTimeMillis
     */
    MulticastNodeFinderChange changeResultWaitTimeMillis(int resultWaitTimeMillis);

    /**
     * @see MulticastNodeFinderConfigurationSchema#ttl
     */
    MulticastNodeFinderChange changeTtl(int ttl);
}
