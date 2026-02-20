package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class TimeoutNowResponseDeserializer implements MessageDeserializer<RpcRequests.TimeoutNowResponse> {
    private final TimeoutNowResponseBuilder msg;

    TimeoutNowResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.timeoutNowResponse();
    }

    @Override
    public Class<RpcRequests.TimeoutNowResponse> klass() {
        return RpcRequests.TimeoutNowResponse.class;
    }

    @Override
    public RpcRequests.TimeoutNowResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("success");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.success(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.TimeoutNowResponse.class);
    }
}
