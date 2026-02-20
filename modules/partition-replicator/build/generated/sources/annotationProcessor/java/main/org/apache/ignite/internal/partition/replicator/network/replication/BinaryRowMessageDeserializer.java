package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class BinaryRowMessageDeserializer implements MessageDeserializer<BinaryRowMessage> {
    private final BinaryRowMessageBuilder msg;

    BinaryRowMessageDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.binaryRowMessage();
    }

    @Override
    public Class<BinaryRowMessage> klass() {
        return BinaryRowMessage.class;
    }

    @Override
    public BinaryRowMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ByteBuffer tmp = reader.readByteBuffer("binaryTuple");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.binaryTuple(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("schemaVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.schemaVersion(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(BinaryRowMessage.class);
    }
}
