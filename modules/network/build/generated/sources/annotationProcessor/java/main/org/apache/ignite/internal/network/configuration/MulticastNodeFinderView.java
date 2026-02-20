package org.apache.ignite.internal.network.configuration;

import java.lang.String;

/**
 * @see MulticastNodeFinderConfigurationSchema
 */
public interface MulticastNodeFinderView extends NodeFinderView {
    /**
     * @see MulticastNodeFinderConfigurationSchema#group
     */
    String group();

    /**
     * @see MulticastNodeFinderConfigurationSchema#port
     */
    int port();

    /**
     * @see MulticastNodeFinderConfigurationSchema#resultWaitTimeMillis
     */
    int resultWaitTimeMillis();

    /**
     * @see MulticastNodeFinderConfigurationSchema#ttl
     */
    int ttl();
}
