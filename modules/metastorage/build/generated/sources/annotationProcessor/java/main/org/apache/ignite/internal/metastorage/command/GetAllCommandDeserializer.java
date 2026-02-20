package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetAllCommandDeserializer implements MessageDeserializer<GetAllCommand> {
    private final GetAllCommandBuilder msg;

    GetAllCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getAllCommand();
    }

    @Override
    public Class<GetAllCommand> klass() {
        return GetAllCommand.class;
    }

    @Override
    public GetAllCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<ByteBuffer> tmp = reader.readList("keys", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.keys(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("revision");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.revision(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(GetAllCommand.class);
    }
}
