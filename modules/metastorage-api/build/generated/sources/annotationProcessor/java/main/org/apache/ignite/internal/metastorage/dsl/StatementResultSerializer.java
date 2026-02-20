package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StatementResultSerializer implements MessageSerializer<StatementResult> {
    public static final StatementResultSerializer INSTANCE;

    static {
        INSTANCE = new StatementResultSerializer();
    }

    private StatementResultSerializer() {
    }

    @Override
    public boolean writeMessage(StatementResult msg, MessageWriter writer) throws
            MessageMappingException {
        StatementResultImpl message = (StatementResultImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("result", message.result());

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
