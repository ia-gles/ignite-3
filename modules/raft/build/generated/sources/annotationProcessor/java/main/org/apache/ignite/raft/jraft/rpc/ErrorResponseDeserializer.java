package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ErrorResponseDeserializer implements MessageDeserializer<RpcRequests.ErrorResponse> {
    private final ErrorResponseBuilder msg;

    ErrorResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.errorResponse();
    }

    @Override
    public Class<RpcRequests.ErrorResponse> klass() {
        return RpcRequests.ErrorResponse.class;
    }

    @Override
    public RpcRequests.ErrorResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("errorCode");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorCode(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("errorMsg");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorMsg(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("leaderId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaderId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Long tmp = reader.readBoxedLong("maxObservableSafeTimeViolatedValue");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.maxObservableSafeTimeViolatedValue(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.ErrorResponse.class);
    }
}
