package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.String;

public interface RefuseJoinMessageBuilder {
    RefuseJoinMessageBuilder reason(String reason);

    String reason();

    RefuseJoinMessage build();
}
