package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.util.Collection;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class CoalescedHeartbeatResponseDeserializer implements MessageDeserializer<RpcRequests.CoalescedHeartbeatResponse> {
    private final CoalescedHeartbeatResponseBuilder msg;

    CoalescedHeartbeatResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.coalescedHeartbeatResponse();
    }

    @Override
    public Class<RpcRequests.CoalescedHeartbeatResponse> klass() {
        return RpcRequests.CoalescedHeartbeatResponse.class;
    }

    @Override
    public RpcRequests.CoalescedHeartbeatResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<Message> tmp = reader.readCollection("messages", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.messages(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.CoalescedHeartbeatResponse.class);
    }
}
