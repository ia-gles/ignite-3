package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StopLeaseProlongationMessageSerializer implements MessageSerializer<StopLeaseProlongationMessage> {
    public static final StopLeaseProlongationMessageSerializer INSTANCE;

    static {
        INSTANCE = new StopLeaseProlongationMessageSerializer();
    }

    private StopLeaseProlongationMessageSerializer() {
    }

    @Override
    public boolean writeMessage(StopLeaseProlongationMessage msg, MessageWriter writer) throws
            MessageMappingException {
        StopLeaseProlongationMessageImpl message = (StopLeaseProlongationMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("groupIdByteArray", message.groupIdByteArray());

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
