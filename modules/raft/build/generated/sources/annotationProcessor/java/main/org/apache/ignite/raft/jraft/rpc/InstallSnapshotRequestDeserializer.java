package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;
import org.apache.ignite.raft.jraft.entity.RaftOutter;

class InstallSnapshotRequestDeserializer implements MessageDeserializer<RpcRequests.InstallSnapshotRequest> {
    private final InstallSnapshotRequestBuilder msg;

    InstallSnapshotRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.installSnapshotRequest();
    }

    @Override
    public Class<RpcRequests.InstallSnapshotRequest> klass() {
        return RpcRequests.InstallSnapshotRequest.class;
    }

    @Override
    public RpcRequests.InstallSnapshotRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                RaftOutter.SnapshotMeta tmp = reader.readMessage("meta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.meta(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                String tmp = reader.readString("peerId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.peerId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("serverId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.serverId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                String tmp = reader.readString("uri");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.uri(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.InstallSnapshotRequest.class);
    }
}
