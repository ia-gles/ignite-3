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

class AddPeerResponseDeserializer implements MessageDeserializer<CliRequests.AddPeerResponse> {
    private final AddPeerResponseBuilder msg;

    AddPeerResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.addPeerResponse();
    }

    @Override
    public Class<CliRequests.AddPeerResponse> klass() {
        return CliRequests.AddPeerResponse.class;
    }

    @Override
    public CliRequests.AddPeerResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Collection<String> tmp = reader.readCollection("newPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Collection<String> tmp = reader.readCollection("oldPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.AddPeerResponse.class);
    }
}
