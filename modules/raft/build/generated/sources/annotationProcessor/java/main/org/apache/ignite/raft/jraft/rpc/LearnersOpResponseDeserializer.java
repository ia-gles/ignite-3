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

class LearnersOpResponseDeserializer implements MessageDeserializer<CliRequests.LearnersOpResponse> {
    private final LearnersOpResponseBuilder msg;

    LearnersOpResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.learnersOpResponse();
    }

    @Override
    public Class<CliRequests.LearnersOpResponse> klass() {
        return CliRequests.LearnersOpResponse.class;
    }

    @Override
    public CliRequests.LearnersOpResponse getMessage() {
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
                Collection<String> tmp = reader.readCollection("oldLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.LearnersOpResponse.class);
    }
}
