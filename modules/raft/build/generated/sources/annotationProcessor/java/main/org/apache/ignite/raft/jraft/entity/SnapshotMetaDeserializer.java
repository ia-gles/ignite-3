package org.apache.ignite.raft.jraft.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class SnapshotMetaDeserializer implements MessageDeserializer<RaftOutter.SnapshotMeta> {
    private final SnapshotMetaBuilder msg;

    SnapshotMetaDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotMeta();
    }

    @Override
    public Class<RaftOutter.SnapshotMeta> klass() {
        return RaftOutter.SnapshotMeta.class;
    }

    @Override
    public RaftOutter.SnapshotMeta getMessage() {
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
                Collection<String> tmp = reader.readCollection("oldLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Collection<String> tmp = reader.readCollection("oldPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                Collection<String> tmp = reader.readCollection("peersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peersList(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RaftOutter.SnapshotMeta.class);
    }
}
