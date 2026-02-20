package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class BinaryTupleMessageDeserializer implements MessageDeserializer<BinaryTupleMessage> {
    private final BinaryTupleMessageBuilder msg;

    BinaryTupleMessageDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.binaryTupleMessage();
    }

    @Override
    public Class<BinaryTupleMessage> klass() {
        return BinaryTupleMessage.class;
    }

    @Override
    public BinaryTupleMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("elementCount");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.elementCount(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ByteBuffer tmp = reader.readByteBuffer("tuple");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tuple(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(BinaryTupleMessage.class);
    }
}
