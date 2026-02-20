package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class TransferLeaderRequestDeserializer implements MessageDeserializer<CliRequests.TransferLeaderRequest> {
    private final TransferLeaderRequestBuilder msg;

    TransferLeaderRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.transferLeaderRequest();
    }

    @Override
    public Class<CliRequests.TransferLeaderRequest> klass() {
        return CliRequests.TransferLeaderRequest.class;
    }

    @Override
    public CliRequests.TransferLeaderRequest getMessage() {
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
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.TransferLeaderRequest.class);
    }
}
