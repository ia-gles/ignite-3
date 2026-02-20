package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CompoundConditionSerializer implements MessageSerializer<CompoundCondition> {
    public static final CompoundConditionSerializer INSTANCE;

    static {
        INSTANCE = new CompoundConditionSerializer();
    }

    private CompoundConditionSerializer() {
    }

    @Override
    public boolean writeMessage(CompoundCondition msg, MessageWriter writer) throws
            MessageMappingException {
        CompoundConditionImpl message = (CompoundConditionImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("leftCondition", message.leftCondition());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("rightCondition", message.rightCondition());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                int idShifted = message.type() == null ? 0 : message.type().id() + 1;
                        boolean written = writer.writeInt("type", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
