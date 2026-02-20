package org.apache.ignite.internal.disaster.system.message;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ResetClusterMessageDeserializer implements MessageDeserializer<ResetClusterMessage> {
    private final ResetClusterMessageBuilder msg;

    ResetClusterMessageDeserializer(SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.msg = messageFactory.resetClusterMessage();
    }

    @Override
    public Class<ResetClusterMessage> klass() {
        return ResetClusterMessage.class;
    }

    @Override
    public ResetClusterMessage getMessage() {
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
                String tmp = reader.readString("conductor");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.conductor(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Set<String> tmp = reader.readSet("currentMetaStorageNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.currentMetaStorageNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                List<UUID> tmp = reader.readList("formerClusterIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.formerClusterIds(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                String tmp = reader.readString("initialClusterConfiguration");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initialClusterConfiguration(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Integer tmp = reader.readBoxedInt("metastorageReplicationFactor");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.metastorageReplicationFactor(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                Set<String> tmp = reader.readSet("newCmgNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newCmgNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                Set<String> tmp = reader.readSet("participatingNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.participatingNodes(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ResetClusterMessage.class);
    }
}
