package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class GetFileRequestDeserializer implements MessageDeserializer<RpcRequests.GetFileRequest> {
    private final GetFileRequestBuilder msg;

    GetFileRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getFileRequest();
    }

    @Override
    public Class<RpcRequests.GetFileRequest> klass() {
        return RpcRequests.GetFileRequest.class;
    }

    @Override
    public RpcRequests.GetFileRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("count");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.count(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("filename");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.filename(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("offset");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.offset(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                boolean tmp = reader.readBoolean("readPartly");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readPartly(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                long tmp = reader.readLong("readerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readerId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.GetFileRequest.class);
    }
}
