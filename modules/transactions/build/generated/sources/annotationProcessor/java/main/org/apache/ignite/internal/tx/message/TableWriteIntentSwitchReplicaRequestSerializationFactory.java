package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TableWriteIntentSwitchReplicaRequestSerializationFactory implements MessageSerializationFactory<TableWriteIntentSwitchReplicaRequest> {
    private final TxMessagesFactory messageFactory;

    public TableWriteIntentSwitchReplicaRequestSerializationFactory(
            TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TableWriteIntentSwitchReplicaRequest> createDeserializer() {
        return new TableWriteIntentSwitchReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TableWriteIntentSwitchReplicaRequest> createSerializer() {
        return TableWriteIntentSwitchReplicaRequestSerializer.INSTANCE;
    }
}
