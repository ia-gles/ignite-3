package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class IifDeserializer implements MessageDeserializer<Iif> {
    private final IifBuilder msg;

    IifDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.iif();
    }

    @Override
    public Class<Iif> klass() {
        return Iif.class;
    }

    @Override
    public Iif getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Statement tmp = reader.readMessage("andThen");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.andThen(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Condition tmp = reader.readMessage("condition");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.condition(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Statement tmp = reader.readMessage("orElse");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.orElse(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(Iif.class);
    }
}
