package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class PingRequestDeserializer implements MessageDeserializer<RpcRequests.PingRequest> {
    private final PingRequestBuilder msg;

    PingRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.pingRequest();
    }

    @Override
    public Class<RpcRequests.PingRequest> klass() {
        return RpcRequests.PingRequest.class;
    }

    @Override
    public RpcRequests.PingRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("sendTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.sendTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.PingRequest.class);
    }
}
