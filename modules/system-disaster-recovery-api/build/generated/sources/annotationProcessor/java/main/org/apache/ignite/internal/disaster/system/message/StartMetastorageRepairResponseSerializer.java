package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StartMetastorageRepairResponseSerializer implements MessageSerializer<StartMetastorageRepairResponse> {
    public static final StartMetastorageRepairResponseSerializer INSTANCE;

    static {
        INSTANCE = new StartMetastorageRepairResponseSerializer();
    }

    private StartMetastorageRepairResponseSerializer() {
    }

    @Override
    public boolean writeMessage(StartMetastorageRepairResponse msg, MessageWriter writer) throws
            MessageMappingException {
        StartMetastorageRepairResponseImpl message = (StartMetastorageRepairResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("raftIndex", message.raftIndex());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("raftTerm", message.raftTerm());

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
