package org.apache.ignite.internal.index.message;

public interface IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder {
    IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder targetCatalogVersion(
            int targetCatalogVersion);

    int targetCatalogVersion();

    IsNodeFinishedRwTransactionsStartedBeforeRequest build();
}
