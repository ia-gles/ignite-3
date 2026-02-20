package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class SnapshotRequestDeserializer implements MessageDeserializer<CliRequests.SnapshotRequest> {
    private final SnapshotRequestBuilder msg;

    SnapshotRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotRequest();
    }

    @Override
    public Class<CliRequests.SnapshotRequest> klass() {
        return CliRequests.SnapshotRequest.class;
    }

    @Override
    public CliRequests.SnapshotRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("forced");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.forced(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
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
        }

        return reader.afterMessageRead(CliRequests.SnapshotRequest.class);
    }
}
