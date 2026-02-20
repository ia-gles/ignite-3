package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class WriteActionRequestSerializationFactory implements MessageSerializationFactory<WriteActionRequest> {
    private final RaftMessagesFactory messageFactory;

    public WriteActionRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<WriteActionRequest> createDeserializer() {
        return new WriteActionRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<WriteActionRequest> createSerializer() {
        return WriteActionRequestSerializer.INSTANCE;
    }
}
