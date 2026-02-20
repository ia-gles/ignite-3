package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LeaseGrantedMessageResponseSerializer implements MessageSerializer<LeaseGrantedMessageResponse> {
    public static final LeaseGrantedMessageResponseSerializer INSTANCE;

    static {
        INSTANCE = new LeaseGrantedMessageResponseSerializer();
    }

    private LeaseGrantedMessageResponseSerializer() {
    }

    @Override
    public boolean writeMessage(LeaseGrantedMessageResponse msg, MessageWriter writer) throws
            MessageMappingException {
        LeaseGrantedMessageResponseImpl message = (LeaseGrantedMessageResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("accepted", message.accepted());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("redirectProposal", message.redirectProposal());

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
