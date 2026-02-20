package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;

class TimedBinaryRowMessageDeserializer implements MessageDeserializer<TimedBinaryRowMessage> {
    private final TimedBinaryRowMessageBuilder msg;

    TimedBinaryRowMessageDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.timedBinaryRowMessage();
    }

    @Override
    public Class<TimedBinaryRowMessage> klass() {
        return TimedBinaryRowMessage.class;
    }

    @Override
    public TimedBinaryRowMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                BinaryRowMessage tmp = reader.readMessage("binaryRowMessage");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.binaryRowMessage(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(TimedBinaryRowMessage.class);
    }
}
