package org.apache.ignite.internal.catalog.compaction.message;

public class CatalogCompactionMessagesFactory {
    public AvailablePartitionsMessageBuilder availablePartitionsMessage() {
        return AvailablePartitionsMessageImpl.builder();
    }

    public CatalogCompactionMinimumTimesRequestBuilder catalogCompactionMinimumTimesRequest() {
        return CatalogCompactionMinimumTimesRequestImpl.builder();
    }

    public CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder catalogCompactionPrepareUpdateTxBeginTimeMessage(
            ) {
        return CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl.builder();
    }

    public CatalogCompactionMinimumTimesResponseBuilder catalogCompactionMinimumTimesResponse() {
        return CatalogCompactionMinimumTimesResponseImpl.builder();
    }
}
