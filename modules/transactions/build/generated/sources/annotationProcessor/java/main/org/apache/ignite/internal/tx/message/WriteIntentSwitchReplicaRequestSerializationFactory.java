package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class WriteIntentSwitchReplicaRequestSerializationFactory implements MessageSerializationFactory<WriteIntentSwitchReplicaRequest> {
    private final TxMessagesFactory messageFactory;

    public WriteIntentSwitchReplicaRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<WriteIntentSwitchReplicaRequest> createDeserializer() {
        return new WriteIntentSwitchReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<WriteIntentSwitchReplicaRequest> createSerializer() {
        return WriteIntentSwitchReplicaRequestSerializer.INSTANCE;
    }
}
