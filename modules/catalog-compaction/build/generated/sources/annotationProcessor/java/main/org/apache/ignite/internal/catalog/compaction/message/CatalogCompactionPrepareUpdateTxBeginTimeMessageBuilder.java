package org.apache.ignite.internal.catalog.compaction.message;

public interface CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder {
    CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder timestamp(long timestamp);

    long timestamp();

    CatalogCompactionPrepareUpdateTxBeginTimeMessage build();
}
