package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class OperationSerializationFactory implements MessageSerializationFactory<Operation> {
    private final MetaStorageMessagesFactory messageFactory;

    public OperationSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<Operation> createDeserializer() {
        return new OperationDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<Operation> createSerializer() {
        return OperationSerializer.INSTANCE;
    }
}
