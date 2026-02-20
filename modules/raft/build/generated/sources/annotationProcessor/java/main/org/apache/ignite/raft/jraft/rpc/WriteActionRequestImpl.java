package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Arrays;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.raft.WriteCommand;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class WriteActionRequestImpl implements WriteActionRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 4001;

    @IgniteToStringInclude
    private final byte[] command;

    @IgniteToStringInclude
    private final WriteCommand deserializedCommand;

    @IgniteToStringInclude
    private final String groupId;

    private WriteActionRequestImpl(byte[] command, WriteCommand deserializedCommand,
            String groupId) {
        this.command = command;
        this.deserializedCommand = deserializedCommand;
        this.groupId = groupId;
    }

    @Override
    public byte[] command() {
        return command;
    }

    @Override
    public WriteCommand deserializedCommand() {
        return deserializedCommand;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public MessageSerializer serializer() {
        return WriteActionRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(WriteActionRequestImpl.class, this);
    }

    @Override
    public short messageType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        var otherMessage = (WriteActionRequestImpl)other;
        return Objects.equals(this.deserializedCommand, otherMessage.deserializedCommand) && Objects.equals(this.groupId, otherMessage.groupId) && Arrays.equals(this.command, otherMessage.command);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.deserializedCommand, this.groupId);
        result = 31 * result + Arrays.hashCode(this.command);
        return result;
    }

    @Override
    public WriteActionRequestImpl clone() {
        try {
            return (WriteActionRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static WriteActionRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (deserializedCommand != null) deserializedCommand.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (deserializedCommand != null) deserializedCommand.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements WriteActionRequestBuilder {
        private byte[] command;

        private WriteCommand deserializedCommand;

        private String groupId;

        @Override
        public WriteActionRequestBuilder command(byte[] command) {
            Objects.requireNonNull(command, "command is not marked @Nullable");
            this.command = command;
            return this;
        }

        @Override
        public WriteActionRequestBuilder deserializedCommand(WriteCommand deserializedCommand) {
            this.deserializedCommand = deserializedCommand;
            return this;
        }

        @Override
        public WriteActionRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public byte[] command() {
            return command;
        }

        @Override
        public WriteCommand deserializedCommand() {
            return deserializedCommand;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public WriteActionRequest build() {
            return new WriteActionRequestImpl(Objects.requireNonNull(command, "command is not marked @Nullable"), deserializedCommand, Objects.requireNonNull(groupId, "groupId is not marked @Nullable"));
        }
    }
}
