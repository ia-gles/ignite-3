package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LeaderChangeNotificationSerializer implements MessageSerializer<CliRequests.LeaderChangeNotification> {
    public static final LeaderChangeNotificationSerializer INSTANCE;

    static {
        INSTANCE = new LeaderChangeNotificationSerializer();
    }

    private LeaderChangeNotificationSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.LeaderChangeNotification msg, MessageWriter writer)
            throws MessageMappingException {
        LeaderChangeNotificationImpl message = (LeaderChangeNotificationImpl) msg;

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
                boolean written = writer.writeLong("term", message.term());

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
