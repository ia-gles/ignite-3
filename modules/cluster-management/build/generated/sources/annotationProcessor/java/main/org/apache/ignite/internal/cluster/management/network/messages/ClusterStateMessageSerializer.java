package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ClusterStateMessageSerializer implements MessageSerializer<ClusterStateMessage> {
    public static final ClusterStateMessageSerializer INSTANCE;

    static {
        INSTANCE = new ClusterStateMessageSerializer();
    }

    private ClusterStateMessageSerializer() {
    }

    @Override
    public boolean writeMessage(ClusterStateMessage msg, MessageWriter writer) throws
            MessageMappingException {
        ClusterStateMessageImpl message = (ClusterStateMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("clusterState", message.clusterState());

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
