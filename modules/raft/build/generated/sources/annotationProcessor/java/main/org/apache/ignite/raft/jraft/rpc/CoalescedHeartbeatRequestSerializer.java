package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CoalescedHeartbeatRequestSerializer implements MessageSerializer<RpcRequests.CoalescedHeartbeatRequest> {
    public static final CoalescedHeartbeatRequestSerializer INSTANCE;

    static {
        INSTANCE = new CoalescedHeartbeatRequestSerializer();
    }

    private CoalescedHeartbeatRequestSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.CoalescedHeartbeatRequest msg, MessageWriter writer)
            throws MessageMappingException {
        CoalescedHeartbeatRequestImpl message = (CoalescedHeartbeatRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeCollection("messages", message.messages(), MessageCollectionItemType.MSG);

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
