package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StartMetastorageRepairRequestSerializer implements MessageSerializer<StartMetastorageRepairRequest> {
    public static final StartMetastorageRepairRequestSerializer INSTANCE;

    static {
        INSTANCE = new StartMetastorageRepairRequestSerializer();
    }

    private StartMetastorageRepairRequestSerializer() {
    }

    @Override
    public boolean writeMessage(StartMetastorageRepairRequest msg, MessageWriter writer) throws
            MessageMappingException {
        StartMetastorageRepairRequestImpl message = (StartMetastorageRepairRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
