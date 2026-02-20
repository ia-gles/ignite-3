package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class IfStatementSerializer implements MessageSerializer<Statement.IfStatement> {
    public static final IfStatementSerializer INSTANCE;

    static {
        INSTANCE = new IfStatementSerializer();
    }

    private IfStatementSerializer() {
    }

    @Override
    public boolean writeMessage(Statement.IfStatement msg, MessageWriter writer) throws
            MessageMappingException {
        IfStatementImpl message = (IfStatementImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("iif", message.iif());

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
