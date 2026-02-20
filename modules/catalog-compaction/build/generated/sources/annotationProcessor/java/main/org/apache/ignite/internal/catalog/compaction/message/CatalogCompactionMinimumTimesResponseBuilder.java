package org.apache.ignite.internal.catalog.compaction.message;

import java.util.List;

public interface CatalogCompactionMinimumTimesResponseBuilder {
    CatalogCompactionMinimumTimesResponseBuilder activeTxMinimumRequiredTime(
            long activeTxMinimumRequiredTime);

    long activeTxMinimumRequiredTime();

    CatalogCompactionMinimumTimesResponseBuilder minimumRequiredTime(long minimumRequiredTime);

    long minimumRequiredTime();

    CatalogCompactionMinimumTimesResponseBuilder partitions(
            List<AvailablePartitionsMessage> partitions);

    List<AvailablePartitionsMessage> partitions();

    CatalogCompactionMinimumTimesResponse build();
}
