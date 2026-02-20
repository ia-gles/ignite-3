package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetCurrentRevisionsCommandSerializer implements MessageSerializer<GetCurrentRevisionsCommand> {
    public static final GetCurrentRevisionsCommandSerializer INSTANCE;

    static {
        INSTANCE = new GetCurrentRevisionsCommandSerializer();
    }

    private GetCurrentRevisionsCommandSerializer() {
    }

    @Override
    public boolean writeMessage(GetCurrentRevisionsCommand msg, MessageWriter writer) throws
            MessageMappingException {
        GetCurrentRevisionsCommandImpl message = (GetCurrentRevisionsCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
