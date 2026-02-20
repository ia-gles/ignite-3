package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.raft.ReadCommand;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class ReadActionRequestDeserializer implements MessageDeserializer<ReadActionRequest> {
    private final ReadActionRequestBuilder msg;

    ReadActionRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.readActionRequest();
    }

    @Override
    public Class<ReadActionRequest> klass() {
        return ReadActionRequest.class;
    }

    @Override
    public ReadActionRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ReadCommand tmp = reader.readMessage("command");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.command(tmp);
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
                boolean tmp = reader.readBoolean("readOnlySafe");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readOnlySafe(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ReadActionRequest.class);
    }
}
