package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class LocalFileMetaSerializationFactory implements MessageSerializationFactory<LocalFileMetaOutter.LocalFileMeta> {
    private final RaftMessagesFactory messageFactory;

    public LocalFileMetaSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalFileMetaOutter.LocalFileMeta> createDeserializer() {
        return new LocalFileMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalFileMetaOutter.LocalFileMeta> createSerializer() {
        return LocalFileMetaSerializer.INSTANCE;
    }
}
