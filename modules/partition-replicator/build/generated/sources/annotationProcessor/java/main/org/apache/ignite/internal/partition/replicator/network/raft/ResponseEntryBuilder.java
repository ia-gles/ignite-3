package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Integer;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;
import org.jetbrains.annotations.Nullable;

public interface ResponseEntryBuilder {
    ResponseEntryBuilder commitPartitionId(int commitPartitionId);

    int commitPartitionId();

    ResponseEntryBuilder commitTableOrZoneId(@Nullable Integer commitTableOrZoneId);

    @Nullable Integer commitTableOrZoneId();

    ResponseEntryBuilder rowId(UUID rowId);

    UUID rowId();

    ResponseEntryBuilder rowVersions(List<BinaryRowMessage> rowVersions);

    List<BinaryRowMessage> rowVersions();

    ResponseEntryBuilder tableId(int tableId);

    int tableId();

    ResponseEntryBuilder timestamps(long[] timestamps);

    long[] timestamps();

    ResponseEntryBuilder txId(@Nullable UUID txId);

    @Nullable UUID txId();

    SnapshotMvDataResponse.ResponseEntry build();
}
