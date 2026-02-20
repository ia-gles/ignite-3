package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class GetLeaderResponseDeserializer implements MessageDeserializer<CliRequests.GetLeaderResponse> {
    private final GetLeaderResponseBuilder msg;

    GetLeaderResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getLeaderResponse();
    }

    @Override
    public Class<CliRequests.GetLeaderResponse> klass() {
        return CliRequests.GetLeaderResponse.class;
    }

    @Override
    public CliRequests.GetLeaderResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("currentTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.currentTerm(tmp);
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
        }

        return reader.afterMessageRead(CliRequests.GetLeaderResponse.class);
    }
}
