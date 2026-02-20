package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;
import org.apache.ignite.raft.jraft.entity.RaftOutter;

class AppendEntriesRequestDeserializer implements MessageDeserializer<RpcRequests.AppendEntriesRequest> {
    private final AppendEntriesRequestBuilder msg;

    AppendEntriesRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.appendEntriesRequest();
    }

    @Override
    public Class<RpcRequests.AppendEntriesRequest> klass() {
        return RpcRequests.AppendEntriesRequest.class;
    }

    @Override
    public RpcRequests.AppendEntriesRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("committedIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.committedIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ByteBuffer tmp = reader.readByteBuffer("data");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.data(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Collection<RaftOutter.EntryMeta> tmp = reader.readCollection("entriesList", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.entriesList(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                long tmp = reader.readLong("prevLogIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.prevLogIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                long tmp = reader.readLong("prevLogTerm");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.prevLogTerm(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                String tmp = reader.readString("serverId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.AppendEntriesRequest.class);
    }
}
