package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class InstallSnapshotResponseSerializer implements MessageSerializer<RpcRequests.InstallSnapshotResponse> {
    public static final InstallSnapshotResponseSerializer INSTANCE;

    static {
        INSTANCE = new InstallSnapshotResponseSerializer();
    }

    private InstallSnapshotResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.InstallSnapshotResponse msg, MessageWriter writer)
            throws MessageMappingException {
        InstallSnapshotResponseImpl message = (InstallSnapshotResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("success", message.success());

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
