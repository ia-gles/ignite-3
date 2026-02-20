package org.apache.ignite.internal.metastorage.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class GetCurrentRevisionsCommandDeserializer implements MessageDeserializer<GetCurrentRevisionsCommand> {
    private final GetCurrentRevisionsCommandBuilder msg;

    GetCurrentRevisionsCommandDeserializer(MetaStorageCommandsFactory messageFactory) {
        this.msg = messageFactory.getCurrentRevisionsCommand();
    }

    @Override
    public Class<GetCurrentRevisionsCommand> klass() {
        return GetCurrentRevisionsCommand.class;
    }

    @Override
    public GetCurrentRevisionsCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(GetCurrentRevisionsCommand.class);
    }
}
