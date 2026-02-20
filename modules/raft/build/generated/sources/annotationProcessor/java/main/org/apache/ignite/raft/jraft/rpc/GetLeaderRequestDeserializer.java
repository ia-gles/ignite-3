package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class GetLeaderRequestDeserializer implements MessageDeserializer<CliRequests.GetLeaderRequest> {
    private final GetLeaderRequestBuilder msg;

    GetLeaderRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getLeaderRequest();
    }

    @Override
    public Class<CliRequests.GetLeaderRequest> klass() {
        return CliRequests.GetLeaderRequest.class;
    }

    @Override
    public CliRequests.GetLeaderRequest getMessage() {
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
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.GetLeaderRequest.class);
    }
}
