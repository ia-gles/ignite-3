package org.apache.ignite.internal.placementdriver.message;

import java.lang.String;
import org.apache.ignite.internal.replicator.ReplicationGroupId;
import org.jetbrains.annotations.Nullable;

public interface StopLeaseProlongationMessageBuilder {
    StopLeaseProlongationMessageBuilder groupId(ReplicationGroupId groupId);

    ReplicationGroupId groupId();

    StopLeaseProlongationMessageBuilder redirectProposal(@Nullable String redirectProposal);

    @Nullable String redirectProposal();

    StopLeaseProlongationMessageBuilder groupIdByteArray(byte[] groupIdByteArray);

    byte[] groupIdByteArray();

    StopLeaseProlongationMessage build();
}
