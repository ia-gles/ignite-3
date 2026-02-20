package org.apache.ignite.internal.cluster.management;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ClusterTagSerializer implements MessageSerializer<ClusterTag> {
    public static final ClusterTagSerializer INSTANCE;

    static {
        INSTANCE = new ClusterTagSerializer();
    }

    private ClusterTagSerializer() {
    }

    @Override
    public boolean writeMessage(ClusterTag msg, MessageWriter writer) throws
            MessageMappingException {
        ClusterTagImpl message = (ClusterTagImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeUuid("clusterId", message.clusterId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("clusterName", message.clusterName());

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
