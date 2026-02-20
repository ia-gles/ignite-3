package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class GetFileResponseDeserializer implements MessageDeserializer<RpcRequests.GetFileResponse> {
    private final GetFileResponseBuilder msg;

    GetFileResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getFileResponse();
    }

    @Override
    public Class<RpcRequests.GetFileResponse> klass() {
        return RpcRequests.GetFileResponse.class;
    }

    @Override
    public RpcRequests.GetFileResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ByteBuffer tmp = reader.readByteBuffer("data");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.data(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                boolean tmp = reader.readBoolean("eof");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.eof(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("readSize");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readSize(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.GetFileResponse.class);
    }
}
