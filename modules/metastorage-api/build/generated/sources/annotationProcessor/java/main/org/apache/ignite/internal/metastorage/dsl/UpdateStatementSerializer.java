package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class UpdateStatementSerializer implements MessageSerializer<Statement.UpdateStatement> {
    public static final UpdateStatementSerializer INSTANCE;

    static {
        INSTANCE = new UpdateStatementSerializer();
    }

    private UpdateStatementSerializer() {
    }

    @Override
    public boolean writeMessage(Statement.UpdateStatement msg, MessageWriter writer) throws
            MessageMappingException {
        UpdateStatementImpl message = (UpdateStatementImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("update", message.update());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
