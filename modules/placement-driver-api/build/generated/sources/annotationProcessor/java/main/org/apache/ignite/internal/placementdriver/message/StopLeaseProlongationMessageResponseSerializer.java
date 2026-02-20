package org.apache.ignite.internal.placementdriver.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class StopLeaseProlongationMessageResponseSerializer implements MessageSerializer<StopLeaseProlongationMessageResponse> {
    public static final StopLeaseProlongationMessageResponseSerializer INSTANCE;

    static {
        INSTANCE = new StopLeaseProlongationMessageResponseSerializer();
    }

    private StopLeaseProlongationMessageResponseSerializer() {
    }

    @Override
    public boolean writeMessage(StopLeaseProlongationMessageResponse msg, MessageWriter writer)
            throws MessageMappingException {
        StopLeaseProlongationMessageResponseImpl message = (StopLeaseProlongationMessageResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("deniedLeaseExpirationTimeLong", message.deniedLeaseExpirationTimeLong());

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
