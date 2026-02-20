package org.apache.ignite.raft.jraft.rpc;

import java.lang.Long;
import java.lang.String;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface AppendEntriesResponseBuilder {
    AppendEntriesResponseBuilder errorCode(int errorCode);

    int errorCode();

    AppendEntriesResponseBuilder errorMsg(@Nullable String errorMsg);

    @Nullable String errorMsg();

    AppendEntriesResponseBuilder lastLogIndex(long lastLogIndex);

    long lastLogIndex();

    AppendEntriesResponseBuilder leaderId(@Nullable String leaderId);

    @Nullable String leaderId();

    AppendEntriesResponseBuilder maxObservableSafeTimeViolatedValue(
            @Nullable Long maxObservableSafeTimeViolatedValue);

    @Nullable Long maxObservableSafeTimeViolatedValue();

    AppendEntriesResponseBuilder success(boolean success);

    boolean success();

    AppendEntriesResponseBuilder term(long term);

    long term();

    AppendEntriesResponseBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    RpcRequests.AppendEntriesResponse build();
}
