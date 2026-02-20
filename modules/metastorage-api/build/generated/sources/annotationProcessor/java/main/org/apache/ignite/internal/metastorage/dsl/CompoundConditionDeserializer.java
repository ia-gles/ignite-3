package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CompoundConditionDeserializer implements MessageDeserializer<CompoundCondition> {
    private final CompoundConditionBuilder msg;

    CompoundConditionDeserializer(MetaStorageMessagesFactory messageFactory) {
        this.msg = messageFactory.compoundCondition();
    }

    @Override
    public Class<CompoundCondition> klass() {
        return CompoundCondition.class;
    }

    @Override
    public CompoundCondition getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Condition tmp = reader.readMessage("leftCondition");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leftCondition(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Condition tmp = reader.readMessage("rightCondition");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rightCondition(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                int shiftedId = reader.readInt("type");

                if (!reader.isLastRead()) {
                    return false;
                }

                CompoundConditionType tmp = shiftedId == 0 ? null : CompoundConditionType.fromId(shiftedId - 1);

                msg.type(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CompoundCondition.class);
    }
}
