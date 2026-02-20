package org.apache.ignite.raft.jraft.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class StablePBMetaDeserializer implements MessageDeserializer<LocalStorageOutter.StablePBMeta> {
    private final StablePBMetaBuilder msg;

    StablePBMetaDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.stablePBMeta();
    }

    @Override
    public Class<LocalStorageOutter.StablePBMeta> klass() {
        return LocalStorageOutter.StablePBMeta.class;
    }

    @Override
    public LocalStorageOutter.StablePBMeta getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("votedFor");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.votedFor(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(LocalStorageOutter.StablePBMeta.class);
    }
}
