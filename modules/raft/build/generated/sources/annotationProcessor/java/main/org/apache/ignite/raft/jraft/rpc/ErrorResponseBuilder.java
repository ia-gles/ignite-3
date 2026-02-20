package org.apache.ignite.raft.jraft.rpc;

import java.lang.Long;
import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface ErrorResponseBuilder {
    ErrorResponseBuilder errorCode(int errorCode);

    int errorCode();

    ErrorResponseBuilder errorMsg(@Nullable String errorMsg);

    @Nullable String errorMsg();

    ErrorResponseBuilder leaderId(@Nullable String leaderId);

    @Nullable String leaderId();

    ErrorResponseBuilder maxObservableSafeTimeViolatedValue(
            @Nullable Long maxObservableSafeTimeViolatedValue);

    @Nullable Long maxObservableSafeTimeViolatedValue();

    RpcRequests.ErrorResponse build();
}
