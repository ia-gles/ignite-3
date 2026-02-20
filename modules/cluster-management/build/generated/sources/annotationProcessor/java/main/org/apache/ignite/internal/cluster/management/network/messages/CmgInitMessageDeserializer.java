package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CmgInitMessageDeserializer implements MessageDeserializer<CmgInitMessage> {
    private final CmgInitMessageBuilder msg;

    CmgInitMessageDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.cmgInitMessage();
    }

    @Override
    public Class<CmgInitMessage> klass() {
        return CmgInitMessage.class;
    }

    @Override
    public CmgInitMessage getMessage() {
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
            case 2: {
                Set<String> tmp = reader.readSet("cmgNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cmgNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("initialClusterConfiguration");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initialClusterConfiguration(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Set<String> tmp = reader.readSet("metaStorageNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metaStorageNodes(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CmgInitMessage.class);
    }
}
