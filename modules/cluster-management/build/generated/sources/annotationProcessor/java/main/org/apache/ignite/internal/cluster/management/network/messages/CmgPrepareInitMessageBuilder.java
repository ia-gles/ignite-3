package org.apache.ignite.internal.cluster.management.network.messages;

public interface CmgPrepareInitMessageBuilder {
    CmgPrepareInitMessageBuilder initInitiatorColocationEnabled(
            boolean initInitiatorColocationEnabled);

    boolean initInitiatorColocationEnabled();

    CmgPrepareInitMessage build();
}
