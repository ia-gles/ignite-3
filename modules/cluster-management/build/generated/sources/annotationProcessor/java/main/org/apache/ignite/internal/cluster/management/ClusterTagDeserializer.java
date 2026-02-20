package org.apache.ignite.internal.cluster.management;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClusterTagDeserializer implements MessageDeserializer<ClusterTag> {
    private final ClusterTagBuilder msg;

    ClusterTagDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.clusterTag();
    }

    @Override
    public Class<ClusterTag> klass() {
        return ClusterTag.class;
    }

    @Override
    public ClusterTag getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                UUID tmp = reader.readUuid("clusterId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("clusterName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterName(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClusterTag.class);
    }
}
