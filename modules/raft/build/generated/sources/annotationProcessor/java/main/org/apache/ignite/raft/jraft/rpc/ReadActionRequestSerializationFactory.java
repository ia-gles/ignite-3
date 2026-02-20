package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ReadActionRequestSerializationFactory implements MessageSerializationFactory<ReadActionRequest> {
    private final RaftMessagesFactory messageFactory;

    public ReadActionRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadActionRequest> createDeserializer() {
        return new ReadActionRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadActionRequest> createSerializer() {
        return ReadActionRequestSerializer.INSTANCE;
    }
}
