package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class WriteIntentSwitchCommandV2SerializationFactory implements MessageSerializationFactory<WriteIntentSwitchCommandV2> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public WriteIntentSwitchCommandV2SerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<WriteIntentSwitchCommandV2> createDeserializer() {
        return new WriteIntentSwitchCommandV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<WriteIntentSwitchCommandV2> createSerializer() {
        return WriteIntentSwitchCommandV2Serializer.INSTANCE;
    }
}
