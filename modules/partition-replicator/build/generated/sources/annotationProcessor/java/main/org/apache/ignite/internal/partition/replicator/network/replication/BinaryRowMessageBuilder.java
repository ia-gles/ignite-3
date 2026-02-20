package org.apache.ignite.internal.partition.replicator.network.replication;

import java.nio.ByteBuffer;

public interface BinaryRowMessageBuilder {
    BinaryRowMessageBuilder binaryTuple(ByteBuffer binaryTuple);

    ByteBuffer binaryTuple();

    BinaryRowMessageBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    BinaryRowMessage build();
}
