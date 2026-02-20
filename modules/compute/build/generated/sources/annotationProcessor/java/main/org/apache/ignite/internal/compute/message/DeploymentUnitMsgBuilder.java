package org.apache.ignite.internal.compute.message;

import java.lang.String;

public interface DeploymentUnitMsgBuilder {
    DeploymentUnitMsgBuilder name(String name);

    String name();

    DeploymentUnitMsgBuilder version(String version);

    String version();

    DeploymentUnitMsg build();
}
