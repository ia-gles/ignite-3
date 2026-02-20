package org.apache.ignite.internal.network.message;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClusterNodeMessageDeserializer implements MessageDeserializer<ClusterNodeMessage> {
    private final ClusterNodeMessageBuilder msg;

    ClusterNodeMessageDeserializer(NetworkMessagesFactory messageFactory) {
        this.msg = messageFactory.clusterNodeMessage();
    }

    @Override
    public Class<ClusterNodeMessage> klass() {
        return ClusterNodeMessage.class;
    }

    @Override
    public ClusterNodeMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("host");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.host(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("name");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.name(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                int tmp = reader.readInt("port");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.port(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClusterNodeMessage.class);
    }
}
