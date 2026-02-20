package org.apache.ignite.internal.deployunit.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class DownloadUnitResponseSerializer implements MessageSerializer<DownloadUnitResponse> {
    public static final DownloadUnitResponseSerializer INSTANCE;

    static {
        INSTANCE = new DownloadUnitResponseSerializer();
    }

    private DownloadUnitResponseSerializer() {
    }

    @Override
    public boolean writeMessage(DownloadUnitResponse msg, MessageWriter writer) throws
            MessageMappingException {
        DownloadUnitResponseImpl message = (DownloadUnitResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("unitContentByteArray", message.unitContentByteArray());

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
