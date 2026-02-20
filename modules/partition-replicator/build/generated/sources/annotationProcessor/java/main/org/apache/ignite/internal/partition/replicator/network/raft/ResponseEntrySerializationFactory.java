package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ResponseEntrySerializationFactory implements MessageSerializationFactory<SnapshotMvDataResponse.ResponseEntry> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ResponseEntrySerializationFactory(PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotMvDataResponse.ResponseEntry> createDeserializer() {
        return new ResponseEntryDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotMvDataResponse.ResponseEntry> createSerializer() {
        return ResponseEntrySerializer.INSTANCE;
    }
}
