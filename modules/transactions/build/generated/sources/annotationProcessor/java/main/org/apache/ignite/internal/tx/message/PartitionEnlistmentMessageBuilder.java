package org.apache.ignite.internal.tx.message;

import java.lang.Integer;
import java.lang.String;
import java.util.Set;

public interface PartitionEnlistmentMessageBuilder {
    PartitionEnlistmentMessageBuilder primaryConsistentId(String primaryConsistentId);

    String primaryConsistentId();

    PartitionEnlistmentMessageBuilder tableIds(Set<Integer> tableIds);

    Set<Integer> tableIds();

    PartitionEnlistmentMessage build();
}
