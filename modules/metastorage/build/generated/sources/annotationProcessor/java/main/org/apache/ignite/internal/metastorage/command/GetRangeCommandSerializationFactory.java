package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetRangeCommandSerializationFactory implements MessageSerializationFactory<GetRangeCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetRangeCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetRangeCommand> createDeserializer() {
        return new GetRangeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetRangeCommand> createSerializer() {
        return GetRangeCommandSerializer.INSTANCE;
    }
}
