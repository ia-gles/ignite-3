package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.cluster.management.ClusterState;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClusterStateMessageDeserializer implements MessageDeserializer<ClusterStateMessage> {
    private final ClusterStateMessageBuilder msg;

    ClusterStateMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.clusterStateMessage();
    }

    @Override
    public Class<ClusterStateMessage> klass() {
        return ClusterStateMessage.class;
    }

    @Override
    public ClusterStateMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterState tmp = reader.readMessage("clusterState");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterState(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClusterStateMessage.class);
    }
}
