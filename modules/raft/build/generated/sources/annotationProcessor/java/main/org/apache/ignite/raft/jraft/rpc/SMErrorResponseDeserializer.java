package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class SMErrorResponseDeserializer implements MessageDeserializer<RpcRequests.SMErrorResponse> {
    private final SMErrorResponseBuilder msg;

    SMErrorResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.sMErrorResponse();
    }

    @Override
    public Class<RpcRequests.SMErrorResponse> klass() {
        return RpcRequests.SMErrorResponse.class;
    }

    @Override
    public RpcRequests.SMErrorResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("errorByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.SMErrorResponse.class);
    }
}
