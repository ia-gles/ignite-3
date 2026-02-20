package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class WriteActionRequestDeserializer implements MessageDeserializer<WriteActionRequest> {
    private final WriteActionRequestBuilder msg;

    WriteActionRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.writeActionRequest();
    }

    @Override
    public Class<WriteActionRequest> klass() {
        return WriteActionRequest.class;
    }

    @Override
    public WriteActionRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("command");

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
        }

        return reader.afterMessageRead(WriteActionRequest.class);
    }
}
