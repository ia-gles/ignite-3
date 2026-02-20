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

class EntryMetaDeserializer implements MessageDeserializer<RaftOutter.EntryMeta> {
    private final EntryMetaBuilder msg;

    EntryMetaDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.entryMeta();
    }

    @Override
    public Class<RaftOutter.EntryMeta> klass() {
        return RaftOutter.EntryMeta.class;
    }

    @Override
    public RaftOutter.EntryMeta getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("checksum");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.checksum(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("dataLen");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.dataLen(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                boolean tmp = reader.readBoolean("hasChecksum");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.hasChecksum(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                Collection<String> tmp = reader.readCollection("learnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.learnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Collection<String> tmp = reader.readCollection("oldLearnersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldLearnersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                Collection<String> tmp = reader.readCollection("oldPeersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldPeersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Collection<String> tmp = reader.readCollection("peersList", MessageCollectionItemType.STRING);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peersList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                int shiftedId = reader.readInt("type");

                if (!reader.isLastRead()) {
                    return false;
                }

                EnumOutter.EntryType tmp = shiftedId == 0 ? null : EnumOutter.EntryType.fromId(shiftedId - 1);

                msg.type(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RaftOutter.EntryMeta.class);
    }
}
