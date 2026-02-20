package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class UpdateMinimumActiveTxBeginTimeCommandDeserializer implements MessageDeserializer<UpdateMinimumActiveTxBeginTimeCommand> {
    private final UpdateMinimumActiveTxBeginTimeCommandBuilder msg;

    UpdateMinimumActiveTxBeginTimeCommandDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.updateMinimumActiveTxBeginTimeCommand();
    }

    @Override
    public Class<UpdateMinimumActiveTxBeginTimeCommand> klass() {
        return UpdateMinimumActiveTxBeginTimeCommand.class;
    }

    @Override
    public UpdateMinimumActiveTxBeginTimeCommand getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                HybridTimestamp tmp = reader.readHybridTimestamp("initiatorTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.initiatorTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                HybridTimestamp tmp = reader.readHybridTimestamp("safeTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.safeTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(UpdateMinimumActiveTxBeginTimeCommand.class);
    }
}
