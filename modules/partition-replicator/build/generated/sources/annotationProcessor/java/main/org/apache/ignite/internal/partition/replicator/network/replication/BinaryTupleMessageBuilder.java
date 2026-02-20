package org.apache.ignite.internal.partition.replicator.network.replication;

import java.nio.ByteBuffer;

public interface BinaryTupleMessageBuilder {
    BinaryTupleMessageBuilder elementCount(int elementCount);

    int elementCount();

    BinaryTupleMessageBuilder tuple(ByteBuffer tuple);

    ByteBuffer tuple();

    BinaryTupleMessage build();
}
