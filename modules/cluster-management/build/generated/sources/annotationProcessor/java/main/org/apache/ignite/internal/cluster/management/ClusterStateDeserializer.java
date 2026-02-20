package org.apache.ignite.internal.cluster.management;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ClusterStateDeserializer implements MessageDeserializer<ClusterState> {
    private final ClusterStateBuilder msg;

    ClusterStateDeserializer(CmgMessagesFactory messageFactory) {
        this.msg = messageFactory.clusterState();
    }

    @Override
    public Class<ClusterState> klass() {
        return ClusterState.class;
    }

    @Override
    public ClusterState getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ClusterTag tmp = reader.readMessage("clusterTag");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.clusterTag(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Set<String> tmp = reader.readSet("cmgNodes", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cmgNodes(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<UUID> tmp = reader.readList("formerClusterIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.formerClusterIds(tmp);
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
            case 5: {
                String tmp = reader.readString("version");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.version(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ClusterState.class);
    }
}
