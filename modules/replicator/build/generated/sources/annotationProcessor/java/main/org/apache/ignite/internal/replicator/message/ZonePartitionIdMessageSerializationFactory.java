package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ZonePartitionIdMessageSerializationFactory implements MessageSerializationFactory<ZonePartitionIdMessage> {
    private final ReplicaMessagesFactory messageFactory;

    public ZonePartitionIdMessageSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ZonePartitionIdMessage> createDeserializer() {
        return new ZonePartitionIdMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ZonePartitionIdMessage> createSerializer() {
        return ZonePartitionIdMessageSerializer.INSTANCE;
    }
}
