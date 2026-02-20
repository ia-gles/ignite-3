package org.apache.ignite.internal.sql.engine.message;

import java.lang.String;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface ErrorMessageBuilder {
    ErrorMessageBuilder code(int code);

    int code();

    ErrorMessageBuilder executionToken(int executionToken);

    int executionToken();

    ErrorMessageBuilder fragmentId(long fragmentId);

    long fragmentId();

    ErrorMessageBuilder message(@Nullable String message);

    @Nullable String message();

    ErrorMessageBuilder queryId(UUID queryId);

    UUID queryId();

    ErrorMessageBuilder traceId(UUID traceId);

    UUID traceId();

    ErrorMessage build();
}
