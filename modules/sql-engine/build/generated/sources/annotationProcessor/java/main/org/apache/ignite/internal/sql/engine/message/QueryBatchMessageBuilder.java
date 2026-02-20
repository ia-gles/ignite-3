package org.apache.ignite.internal.sql.engine.message;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryTupleMessage;
import org.jetbrains.annotations.Nullable;

public interface QueryBatchMessageBuilder {
    QueryBatchMessageBuilder batchId(int batchId);

    int batchId();

    QueryBatchMessageBuilder exchangeId(long exchangeId);

    long exchangeId();

    QueryBatchMessageBuilder executionToken(int executionToken);

    int executionToken();

    QueryBatchMessageBuilder fragmentId(long fragmentId);

    long fragmentId();

    QueryBatchMessageBuilder last(boolean last);

    boolean last();

    QueryBatchMessageBuilder queryId(UUID queryId);

    UUID queryId();

    QueryBatchMessageBuilder rows(List<BinaryTupleMessage> rows);

    List<BinaryTupleMessage> rows();

    QueryBatchMessageBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    QueryBatchMessage build();
}
