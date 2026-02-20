package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CmgInitMessageSerializer implements MessageSerializer<CmgInitMessage> {
    public static final CmgInitMessageSerializer INSTANCE;

    static {
        INSTANCE = new CmgInitMessageSerializer();
    }

    private CmgInitMessageSerializer() {
    }

    @Override
    public boolean writeMessage(CmgInitMessage msg, MessageWriter writer) throws
            MessageMappingException {
        CmgInitMessageImpl message = (CmgInitMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 5)) {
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
            case 2: {
                boolean written = writer.writeSet("cmgNodes", message.cmgNodes(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeString("initialClusterConfiguration", message.initialClusterConfiguration());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeSet("metaStorageNodes", message.metaStorageNodes(), MessageCollectionItemType.STRING);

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
