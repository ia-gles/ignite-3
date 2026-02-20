package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class RemovePeerRequestDeserializer implements MessageDeserializer<CliRequests.RemovePeerRequest> {
    private final RemovePeerRequestBuilder msg;

    RemovePeerRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.removePeerRequest();
    }

    @Override
    public Class<CliRequests.RemovePeerRequest> klass() {
        return CliRequests.RemovePeerRequest.class;
    }

    @Override
    public CliRequests.RemovePeerRequest getMessage() {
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

        return reader.afterMessageRead(CliRequests.RemovePeerRequest.class);
    }
}
