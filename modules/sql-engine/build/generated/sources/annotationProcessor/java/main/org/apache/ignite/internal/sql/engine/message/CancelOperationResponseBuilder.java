package org.apache.ignite.internal.sql.engine.message;

import java.lang.Boolean;
import java.lang.Throwable;
import org.jetbrains.annotations.Nullable;

public interface CancelOperationResponseBuilder {
    CancelOperationResponseBuilder error(@Nullable Throwable error);

    @Nullable Throwable error();

    CancelOperationResponseBuilder result(@Nullable Boolean result);

    @Nullable Boolean result();

    CancelOperationResponseBuilder errorByteArray(byte @Nullable [] errorByteArray);

    byte @Nullable [] errorByteArray();

    CancelOperationResponse build();
}
