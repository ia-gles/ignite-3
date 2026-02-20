package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ClusterNodeMessageSerializer implements MessageSerializer<ClusterNodeMessage> {
    public static final ClusterNodeMessageSerializer INSTANCE;

    static {
        INSTANCE = new ClusterNodeMessageSerializer();
    }

    private ClusterNodeMessageSerializer() {
    }

    @Override
    public boolean writeMessage(ClusterNodeMessage msg, MessageWriter writer) throws
            MessageMappingException {
        ClusterNodeMessageImpl message = (ClusterNodeMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 7)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("host", message.host());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeUuid("id", message.id());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("name", message.name());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeInt("port", message.port());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeList("storageProfiles", message.storageProfiles(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeMap("systemAttributes", message.systemAttributes(), MessageCollectionItemType.STRING, MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeMap("userAttributes", message.userAttributes(), MessageCollectionItemType.STRING, MessageCollectionItemType.STRING);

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
