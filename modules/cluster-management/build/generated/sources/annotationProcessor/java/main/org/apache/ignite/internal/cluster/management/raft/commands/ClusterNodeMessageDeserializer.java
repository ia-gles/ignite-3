package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClusterNodeMessageDeserializer implements MessageDeserializer<ClusterNodeMessage> {
    private final ClusterNodeMessageBuilder msg;

    ClusterNodeMessageDeserializer(CmgMessagesFactory messageFactory) {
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
            case 4: {
                List<String> tmp = reader.readList("storageProfiles", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.storageProfiles(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                Map<String, String> tmp = reader.readMap("systemAttributes", MessageCollectionItemType.STRING, MessageCollectionItemType.STRING, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.systemAttributes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Map<String, String> tmp = reader.readMap("userAttributes", MessageCollectionItemType.STRING, MessageCollectionItemType.STRING, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.userAttributes(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClusterNodeMessage.class);
    }
}
