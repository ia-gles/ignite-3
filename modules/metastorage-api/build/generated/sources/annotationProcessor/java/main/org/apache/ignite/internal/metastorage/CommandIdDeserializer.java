package org.apache.ignite.internal.metastorage;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.metastorage.dsl.MetaStorageMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CommandIdDeserializer implements MessageDeserializer<CommandId> {
    private final CommandIdBuilder msg;

    CommandIdDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.commandId();
    }

    @Override
    public Class<CommandId> klass() {
        return CommandId.class;
    }

    @Override
    public CommandId getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("counter");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.counter(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("nodeId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.nodeId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CommandId.class);
    }
}
