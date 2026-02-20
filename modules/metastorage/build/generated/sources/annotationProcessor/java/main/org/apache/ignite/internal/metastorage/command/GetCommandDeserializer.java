package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetCommandDeserializer implements MessageDeserializer<GetCommand> {
    private final GetCommandBuilder msg;

    GetCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getCommand();
    }

    @Override
    public Class<GetCommand> klass() {
        return GetCommand.class;
    }

    @Override
    public GetCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ByteBuffer tmp = reader.readByteBuffer("key");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.key(tmp);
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

        return reader.afterMessageRead(GetCommand.class);
    }
}
