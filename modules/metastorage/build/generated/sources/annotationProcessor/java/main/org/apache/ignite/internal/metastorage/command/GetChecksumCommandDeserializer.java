package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetChecksumCommandDeserializer implements MessageDeserializer<GetChecksumCommand> {
    private final GetChecksumCommandBuilder msg;

    GetChecksumCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getChecksumCommand();
    }

    @Override
    public Class<GetChecksumCommand> klass() {
        return GetChecksumCommand.class;
    }

    @Override
    public GetChecksumCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("revision");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.revision(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(GetChecksumCommand.class);
    }
}
