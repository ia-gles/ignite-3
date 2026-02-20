package org.apache.ignite.internal.sql.engine.message;

import java.util.UUID;
import org.apache.ignite.internal.sql.engine.exec.SharedState;
import org.jetbrains.annotations.Nullable;

public interface QueryBatchRequestMessageBuilder {
    QueryBatchRequestMessageBuilder amountOfBatches(int amountOfBatches);

    int amountOfBatches();

    QueryBatchRequestMessageBuilder exchangeId(long exchangeId);

    long exchangeId();

    QueryBatchRequestMessageBuilder executionToken(int executionToken);

    int executionToken();

    QueryBatchRequestMessageBuilder fragmentId(long fragmentId);

    long fragmentId();

    QueryBatchRequestMessageBuilder queryId(UUID queryId);

    UUID queryId();

    QueryBatchRequestMessageBuilder sharedState(@Nullable SharedState sharedState);

    @Nullable SharedState sharedState();

    QueryBatchRequestMessageBuilder sharedStateByteArray(byte @Nullable [] sharedStateByteArray);

    byte @Nullable [] sharedStateByteArray();

    QueryBatchRequestMessage build();
}
