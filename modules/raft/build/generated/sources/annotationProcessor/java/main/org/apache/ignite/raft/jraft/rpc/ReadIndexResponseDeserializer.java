package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ReadIndexResponseDeserializer implements MessageDeserializer<RpcRequests.ReadIndexResponse> {
    private final ReadIndexResponseBuilder msg;

    ReadIndexResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.readIndexResponse();
    }

    @Override
    public Class<RpcRequests.ReadIndexResponse> klass() {
        return RpcRequests.ReadIndexResponse.class;
    }

    @Override
    public RpcRequests.ReadIndexResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("index");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.index(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                boolean tmp = reader.readBoolean("success");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.success(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.ReadIndexResponse.class);
    }
}
