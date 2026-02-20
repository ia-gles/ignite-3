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

class GetPeersResponseDeserializer implements MessageDeserializer<CliRequests.GetPeersResponse> {
    private final GetPeersResponseBuilder msg;

    GetPeersResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.getPeersResponse();
    }

    @Override
    public Class<CliRequests.GetPeersResponse> klass() {
        return CliRequests.GetPeersResponse.class;
    }

    @Override
    public CliRequests.GetPeersResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<String> tmp = reader.readCollection("learnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.learnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Collection<String> tmp = reader.readCollection("peersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.GetPeersResponse.class);
    }
}
