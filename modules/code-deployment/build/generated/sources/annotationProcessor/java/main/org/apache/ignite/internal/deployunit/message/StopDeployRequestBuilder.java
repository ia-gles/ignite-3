package org.apache.ignite.internal.deployunit.message;

import java.lang.String;

public interface StopDeployRequestBuilder {
    StopDeployRequestBuilder id(String id);

    String id();

    StopDeployRequestBuilder version(String version);

    String version();

    StopDeployRequest build();
}
