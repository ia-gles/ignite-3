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

class ChangePeersAndLearnersAsyncResponseDeserializer implements MessageDeserializer<CliRequests.ChangePeersAndLearnersAsyncResponse> {
    private final ChangePeersAndLearnersAsyncResponseBuilder msg;

    ChangePeersAndLearnersAsyncResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.changePeersAndLearnersAsyncResponse();
    }

    @Override
    public Class<CliRequests.ChangePeersAndLearnersAsyncResponse> klass() {
        return CliRequests.ChangePeersAndLearnersAsyncResponse.class;
    }

    @Override
    public CliRequests.ChangePeersAndLearnersAsyncResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<String> tmp = reader.readCollection("newLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Collection<String> tmp = reader.readCollection("newPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Collection<String> tmp = reader.readCollection("oldLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Collection<String> tmp = reader.readCollection("oldPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.ChangePeersAndLearnersAsyncResponse.class);
    }
}
