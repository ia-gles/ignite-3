package org.apache.ignite.internal.index.message;

public interface IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder {
    IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder finished(boolean finished);

    boolean finished();

    IsNodeFinishedRwTransactionsStartedBeforeResponse build();
}
