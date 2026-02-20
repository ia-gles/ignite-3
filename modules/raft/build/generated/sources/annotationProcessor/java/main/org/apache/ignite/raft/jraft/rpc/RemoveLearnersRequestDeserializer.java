package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class RemoveLearnersRequestDeserializer implements MessageDeserializer<CliRequests.RemoveLearnersRequest> {
    private final RemoveLearnersRequestBuilder msg;

    RemoveLearnersRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.removeLearnersRequest();
    }

    @Override
    public Class<CliRequests.RemoveLearnersRequest> klass() {
        return CliRequests.RemoveLearnersRequest.class;
    }

    @Override
    public CliRequests.RemoveLearnersRequest getMessage() {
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
                Collection<String> tmp = reader.readCollection("learnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.learnersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.RemoveLearnersRequest.class);
    }
}
