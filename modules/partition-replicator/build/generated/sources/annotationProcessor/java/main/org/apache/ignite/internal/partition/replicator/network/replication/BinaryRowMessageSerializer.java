package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BinaryRowMessageSerializer implements MessageSerializer<BinaryRowMessage> {
    public static final BinaryRowMessageSerializer INSTANCE;

    static {
        INSTANCE = new BinaryRowMessageSerializer();
    }

    private BinaryRowMessageSerializer() {
    }

    @Override
    public boolean writeMessage(BinaryRowMessage msg, MessageWriter writer) throws
            MessageMappingException {
        BinaryRowMessageImpl message = (BinaryRowMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("binaryTuple", message.binaryTuple());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("schemaVersion", message.schemaVersion());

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
