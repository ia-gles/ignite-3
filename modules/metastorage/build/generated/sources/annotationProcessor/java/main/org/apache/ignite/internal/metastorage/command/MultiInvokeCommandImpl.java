package org.apache.ignite.internal.metastorage.command;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Iif;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class MultiInvokeCommandImpl implements MultiInvokeCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 11;

    @IgniteToStringInclude
    private final CommandId id;

    @IgniteToStringInclude
    private final Iif iif;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    private MultiInvokeCommandImpl(CommandId id, Iif iif, HybridTimestamp initiatorTime,
            HybridTimestamp safeTime) {
        this.id = id;
        this.iif = iif;
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
    }

    @Override
    public CommandId id() {
        return id;
    }

    @Override
    public Iif iif() {
        return iif;
    }

    @Override
    public HybridTimestamp initiatorTime() {
        return initiatorTime;
    }

    @Override
    public void safeTime(HybridTimestamp safeTime) {
        this.safeTime = safeTime;
    }

    @Override
    public HybridTimestamp safeTime() {
        return safeTime;
    }

    @Override
    public MessageSerializer serializer() {
        return MultiInvokeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(MultiInvokeCommandImpl.class, this);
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
        var otherMessage = (MultiInvokeCommandImpl)other;
        return Objects.equals(this.id, otherMessage.id) && Objects.equals(this.iif, otherMessage.iif) && Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.id, this.iif, this.initiatorTime, this.safeTime);
        return result;
    }

    @Override
    public MultiInvokeCommandImpl clone() {
        try {
            return (MultiInvokeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static MultiInvokeCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (id != null) id.prepareMarshal(usedDescriptors, marshaller);
        if (iif != null) iif.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (id != null) id.unmarshal(marshaller, descriptorsObj);
        if (iif != null) iif.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements MultiInvokeCommandBuilder {
        private CommandId id;

        private Iif iif;

        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        @Override
        public MultiInvokeCommandBuilder id(CommandId id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public MultiInvokeCommandBuilder iif(Iif iif) {
            Objects.requireNonNull(iif, "iif is not marked @Nullable");
            this.iif = iif;
            return this;
        }

        @Override
        public MultiInvokeCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public MultiInvokeCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public CommandId id() {
            return id;
        }

        @Override
        public Iif iif() {
            return iif;
        }

        @Override
        public HybridTimestamp initiatorTime() {
            return initiatorTime;
        }

        @Override
        public HybridTimestamp safeTime() {
            return safeTime;
        }

        @Override
        public MultiInvokeCommand build() {
            return new MultiInvokeCommandImpl(Objects.requireNonNull(id, "id is not marked @Nullable"), Objects.requireNonNull(iif, "iif is not marked @Nullable"), Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime);
        }
    }
}
