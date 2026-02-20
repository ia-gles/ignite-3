package org.apache.ignite.internal.index.message;

public class IndexMessagesFactory {
    public IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder isNodeFinishedRwTransactionsStartedBeforeResponse(
            ) {
        return IsNodeFinishedRwTransactionsStartedBeforeResponseImpl.builder();
    }

    public IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder isNodeFinishedRwTransactionsStartedBeforeRequest(
            ) {
        return IsNodeFinishedRwTransactionsStartedBeforeRequestImpl.builder();
    }
}
