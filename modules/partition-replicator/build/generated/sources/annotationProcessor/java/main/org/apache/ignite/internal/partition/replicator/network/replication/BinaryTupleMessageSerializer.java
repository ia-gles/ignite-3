package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BinaryTupleMessageSerializer implements MessageSerializer<BinaryTupleMessage> {
    public static final BinaryTupleMessageSerializer INSTANCE;

    static {
        INSTANCE = new BinaryTupleMessageSerializer();
    }

    private BinaryTupleMessageSerializer() {
    }

    @Override
    public boolean writeMessage(BinaryTupleMessage msg, MessageWriter writer) throws
            MessageMappingException {
        BinaryTupleMessageImpl message = (BinaryTupleMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("elementCount", message.elementCount());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByteBuffer("tuple", message.tuple());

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
