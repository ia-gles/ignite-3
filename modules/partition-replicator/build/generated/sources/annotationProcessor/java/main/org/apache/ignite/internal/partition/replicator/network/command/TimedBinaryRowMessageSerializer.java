package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TimedBinaryRowMessageSerializer implements MessageSerializer<TimedBinaryRowMessage> {
    public static final TimedBinaryRowMessageSerializer INSTANCE;

    static {
        INSTANCE = new TimedBinaryRowMessageSerializer();
    }

    private TimedBinaryRowMessageSerializer() {
    }

    @Override
    public boolean writeMessage(TimedBinaryRowMessage msg, MessageWriter writer) throws
            MessageMappingException {
        TimedBinaryRowMessageImpl message = (TimedBinaryRowMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("binaryRowMessage", message.binaryRowMessage());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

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
