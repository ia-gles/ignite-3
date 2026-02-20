package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ChangePeersAndLearnersAsyncRequestDeserializer implements MessageDeserializer<CliRequests.ChangePeersAndLearnersAsyncRequest> {
    private final ChangePeersAndLearnersAsyncRequestBuilder msg;

    ChangePeersAndLearnersAsyncRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.changePeersAndLearnersAsyncRequest();
    }

    @Override
    public Class<CliRequests.ChangePeersAndLearnersAsyncRequest> klass() {
        return CliRequests.ChangePeersAndLearnersAsyncRequest.class;
    }

    @Override
    public CliRequests.ChangePeersAndLearnersAsyncRequest getMessage() {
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
                Collection<String> tmp = reader.readCollection("newLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Collection<String> tmp = reader.readCollection("newPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Long tmp = reader.readBoxedLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.ChangePeersAndLearnersAsyncRequest.class);
    }
}
