package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class GetPeersRequestDeserializer implements MessageDeserializer<CliRequests.GetPeersRequest> {
    private final GetPeersRequestBuilder msg;

    GetPeersRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getPeersRequest();
    }

    @Override
    public Class<CliRequests.GetPeersRequest> klass() {
        return CliRequests.GetPeersRequest.class;
    }

    @Override
    public CliRequests.GetPeersRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("leaderId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaderId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                boolean tmp = reader.readBoolean("onlyAlive");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.onlyAlive(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.GetPeersRequest.class);
    }
}
