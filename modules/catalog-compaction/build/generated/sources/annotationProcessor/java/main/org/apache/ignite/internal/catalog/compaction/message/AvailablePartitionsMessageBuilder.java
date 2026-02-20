package org.apache.ignite.internal.catalog.compaction.message;

import java.util.BitSet;

public interface AvailablePartitionsMessageBuilder {
    AvailablePartitionsMessageBuilder partitions(BitSet partitions);

    BitSet partitions();

    AvailablePartitionsMessageBuilder tableId(int tableId);

    int tableId();

    AvailablePartitionsMessage build();
}
