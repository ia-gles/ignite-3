package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class EntryMetaSerializationFactory implements MessageSerializationFactory<RaftOutter.EntryMeta> {
    private final RaftMessagesFactory messageFactory;

    public EntryMetaSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RaftOutter.EntryMeta> createDeserializer() {
        return new EntryMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RaftOutter.EntryMeta> createSerializer() {
        return EntryMetaSerializer.INSTANCE;
    }
}
