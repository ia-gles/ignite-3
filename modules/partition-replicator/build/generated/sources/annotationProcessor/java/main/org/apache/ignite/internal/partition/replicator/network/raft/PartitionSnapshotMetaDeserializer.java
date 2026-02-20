package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class PartitionSnapshotMetaDeserializer implements MessageDeserializer<PartitionSnapshotMeta> {
    private final PartitionSnapshotMetaBuilder msg;

    PartitionSnapshotMetaDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.partitionSnapshotMeta();
    }

    @Override
    public Class<PartitionSnapshotMeta> klass() {
        return PartitionSnapshotMeta.class;
    }

    @Override
    public PartitionSnapshotMeta getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("cfgIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cfgIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("cfgTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.cfgTerm(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("lastIncludedIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lastIncludedIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                long tmp = reader.readLong("lastIncludedTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lastIncludedTerm(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Collection<String> tmp = reader.readCollection("learnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.learnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                long tmp = reader.readLong("leaseStartTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaseStartTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Map<Integer, UUID> tmp = reader.readMap("nextRowIdToBuildByIndexId", MessageCollectionItemType.INT, MessageCollectionItemType.UUID, false);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.nextRowIdToBuildByIndexId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                Collection<String> tmp = reader.readCollection("oldLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                Collection<String> tmp = reader.readCollection("oldPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                Collection<String> tmp = reader.readCollection("peersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 10: {
                UUID tmp = reader.readUuid("primaryReplicaNodeId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryReplicaNodeId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 11: {
                String tmp = reader.readString("primaryReplicaNodeName");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryReplicaNodeName(tmp);
                reader.incrementState();
            }
            // Falls through
            case 12: {
                int tmp = reader.readInt("requiredCatalogVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.requiredCatalogVersion(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(PartitionSnapshotMeta.class);
    }
}
