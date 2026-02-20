package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ReadIndexRequestDeserializer implements MessageDeserializer<RpcRequests.ReadIndexRequest> {
    private final ReadIndexRequestBuilder msg;

    ReadIndexRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.readIndexRequest();
    }

    @Override
    public Class<RpcRequests.ReadIndexRequest> klass() {
        return RpcRequests.ReadIndexRequest.class;
    }

    @Override
    public RpcRequests.ReadIndexRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<ByteBuffer> tmp = reader.readList("entriesList", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.entriesList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("serverId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.ReadIndexRequest.class);
    }
}
