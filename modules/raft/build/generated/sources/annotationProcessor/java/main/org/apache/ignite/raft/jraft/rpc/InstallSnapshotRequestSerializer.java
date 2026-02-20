package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class InstallSnapshotRequestSerializer implements MessageSerializer<RpcRequests.InstallSnapshotRequest> {
    public static final InstallSnapshotRequestSerializer INSTANCE;

    static {
        INSTANCE = new InstallSnapshotRequestSerializer();
    }

    private InstallSnapshotRequestSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.InstallSnapshotRequest msg, MessageWriter writer) throws
            MessageMappingException {
        InstallSnapshotRequestImpl message = (InstallSnapshotRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 6)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("meta", message.meta());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("peerId", message.peerId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeString("serverId", message.serverId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeLong("term", message.term());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeString("uri", message.uri());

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
