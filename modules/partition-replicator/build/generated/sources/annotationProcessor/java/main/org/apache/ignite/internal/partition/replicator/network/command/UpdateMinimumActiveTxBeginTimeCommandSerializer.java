package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class UpdateMinimumActiveTxBeginTimeCommandSerializer implements MessageSerializer<UpdateMinimumActiveTxBeginTimeCommand> {
    public static final UpdateMinimumActiveTxBeginTimeCommandSerializer INSTANCE;

    static {
        INSTANCE = new UpdateMinimumActiveTxBeginTimeCommandSerializer();
    }

    private UpdateMinimumActiveTxBeginTimeCommandSerializer() {
    }

    @Override
    public boolean writeMessage(UpdateMinimumActiveTxBeginTimeCommand msg, MessageWriter writer)
            throws MessageMappingException {
        UpdateMinimumActiveTxBeginTimeCommandImpl message = (UpdateMinimumActiveTxBeginTimeCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeHybridTimestamp("safeTime", message.safeTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeLong("timestamp", message.timestamp());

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
