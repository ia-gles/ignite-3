package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ActionResponseSerializationFactory implements MessageSerializationFactory<ActionResponse> {
    private final RaftMessagesFactory messageFactory;

    public ActionResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ActionResponse> createDeserializer() {
        return new ActionResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ActionResponse> createSerializer() {
        return ActionResponseSerializer.INSTANCE;
    }
}
