package org.apache.ignite.internal.sql.engine.message;

import java.lang.Throwable;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface QueryStartResponseBuilder {
    QueryStartResponseBuilder error(@Nullable Throwable error);

    @Nullable Throwable error();

    QueryStartResponseBuilder executionToken(int executionToken);

    int executionToken();

    QueryStartResponseBuilder fragmentId(long fragmentId);

    long fragmentId();

    QueryStartResponseBuilder queryId(UUID queryId);

    UUID queryId();

    QueryStartResponseBuilder errorByteArray(byte @Nullable [] errorByteArray);

    byte @Nullable [] errorByteArray();

    QueryStartResponse build();
}
