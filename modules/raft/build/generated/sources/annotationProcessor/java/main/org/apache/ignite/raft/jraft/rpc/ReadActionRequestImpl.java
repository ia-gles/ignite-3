package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.raft.ReadCommand;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ReadActionRequestImpl implements ReadActionRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 4000;

    @IgniteToStringInclude
    private final ReadCommand command;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final boolean readOnlySafe;

    private ReadActionRequestImpl(ReadCommand command, String groupId, boolean readOnlySafe) {
        this.command = command;
        this.groupId = groupId;
        this.readOnlySafe = readOnlySafe;
    }

    @Override
    public ReadCommand command() {
        return command;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public boolean readOnlySafe() {
        return readOnlySafe;
    }

    @Override
    public MessageSerializer serializer() {
        return ReadActionRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadActionRequestImpl.class, this);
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
        var otherMessage = (ReadActionRequestImpl)other;
        return Objects.equals(this.command, otherMessage.command) && Objects.equals(this.groupId, otherMessage.groupId) && this.readOnlySafe == otherMessage.readOnlySafe;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.readOnlySafe, this.command, this.groupId);
        return result;
    }

    @Override
    public ReadActionRequestImpl clone() {
        try {
            return (ReadActionRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadActionRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (command != null) command.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (command != null) command.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements ReadActionRequestBuilder {
        private ReadCommand command;

        private String groupId;

        private boolean readOnlySafe;

        @Override
        public ReadActionRequestBuilder command(ReadCommand command) {
            Objects.requireNonNull(command, "command is not marked @Nullable");
            this.command = command;
            return this;
        }

        @Override
        public ReadActionRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ReadActionRequestBuilder readOnlySafe(boolean readOnlySafe) {
            this.readOnlySafe = readOnlySafe;
            return this;
        }

        @Override
        public ReadCommand command() {
            return command;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public boolean readOnlySafe() {
            return readOnlySafe;
        }

        @Override
        public ReadActionRequest build() {
            return new ReadActionRequestImpl(Objects.requireNonNull(command, "command is not marked @Nullable"), Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), readOnlySafe);
        }
    }
}
