package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.util.Collection;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class CoalescedHeartbeatRequestDeserializer implements MessageDeserializer<RpcRequests.CoalescedHeartbeatRequest> {
    private final CoalescedHeartbeatRequestBuilder msg;

    CoalescedHeartbeatRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.coalescedHeartbeatRequest();
    }

    @Override
    public Class<RpcRequests.CoalescedHeartbeatRequest> klass() {
        return RpcRequests.CoalescedHeartbeatRequest.class;
    }

    @Override
    public RpcRequests.CoalescedHeartbeatRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<RpcRequests.AppendEntriesRequest> tmp = reader.readCollection("messages", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.messages(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.CoalescedHeartbeatRequest.class);
    }
}
