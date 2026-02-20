package org.apache.ignite.internal.tx.message;

import java.lang.Integer;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface WriteIntentSwitchReplicaRequestBuilder {
    WriteIntentSwitchReplicaRequestBuilder commit(boolean commit);

    boolean commit();

    WriteIntentSwitchReplicaRequestBuilder commitTimestamp(
            @Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    WriteIntentSwitchReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    WriteIntentSwitchReplicaRequestBuilder tableIds(Set<Integer> tableIds);

    Set<Integer> tableIds();

    WriteIntentSwitchReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    WriteIntentSwitchReplicaRequestBuilder txId(UUID txId);

    UUID txId();

    WriteIntentSwitchReplicaRequest build();
}
