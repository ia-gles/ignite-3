package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LeaseGrantedMessageSerializer implements MessageSerializer<LeaseGrantedMessage> {
    public static final LeaseGrantedMessageSerializer INSTANCE;

    static {
        INSTANCE = new LeaseGrantedMessageSerializer();
    }

    private LeaseGrantedMessageSerializer() {
    }

    @Override
    public boolean writeMessage(LeaseGrantedMessage msg, MessageWriter writer) throws
            MessageMappingException {
        LeaseGrantedMessageImpl message = (LeaseGrantedMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("force", message.force());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByteArray("groupIdByteArray", message.groupIdByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeHybridTimestamp("leaseExpirationTime", message.leaseExpirationTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeHybridTimestamp("leaseStartTime", message.leaseStartTime());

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
