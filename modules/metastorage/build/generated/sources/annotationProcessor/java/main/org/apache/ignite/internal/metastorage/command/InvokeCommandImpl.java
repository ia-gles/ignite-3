package org.apache.ignite.internal.metastorage.command;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.metastorage.CommandId;
import org.apache.ignite.internal.metastorage.dsl.Condition;
import org.apache.ignite.internal.metastorage.dsl.Operation;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class InvokeCommandImpl implements InvokeCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 10;

    @IgniteToStringInclude
    private final Condition condition;

    @IgniteToStringInclude
    private final List<Operation> failure;

    @IgniteToStringInclude
    private final CommandId id;

    @IgniteToStringInclude
    private final HybridTimestamp initiatorTime;

    @IgniteToStringInclude
    private HybridTimestamp safeTime;

    @IgniteToStringInclude
    private final List<Operation> success;

    private InvokeCommandImpl(Condition condition, List<Operation> failure, CommandId id,
            HybridTimestamp initiatorTime, HybridTimestamp safeTime, List<Operation> success) {
        this.condition = condition;
        this.failure = failure;
        this.id = id;
        this.initiatorTime = initiatorTime;
        this.safeTime = safeTime;
        this.success = success;
    }

    @Override
    public Condition condition() {
        return condition;
    }

    @Override
    public List<Operation> failure() {
        return failure;
    }

    @Override
    public CommandId id() {
        return id;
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
    public List<Operation> success() {
        return success;
    }

    @Override
    public MessageSerializer serializer() {
        return InvokeCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InvokeCommandImpl.class, this);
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
        var otherMessage = (InvokeCommandImpl)other;
        return Objects.equals(this.condition, otherMessage.condition) && Objects.equals(this.failure, otherMessage.failure) && Objects.equals(this.id, otherMessage.id) && Objects.equals(this.initiatorTime, otherMessage.initiatorTime) && Objects.equals(this.safeTime, otherMessage.safeTime) && Objects.equals(this.success, otherMessage.success);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.condition, this.failure, this.id, this.initiatorTime, this.safeTime, this.success);
        return result;
    }

    @Override
    public InvokeCommandImpl clone() {
        try {
            return (InvokeCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InvokeCommandBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (condition != null) condition.prepareMarshal(usedDescriptors, marshaller);
        if (failure != null) {
            for (Operation obj : failure) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

        if (id != null) id.prepareMarshal(usedDescriptors, marshaller);
        if (success != null) {
            for (Operation obj : success) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (condition != null) condition.unmarshal(marshaller, descriptorsObj);
        if (failure != null) {
            for (Operation obj : failure) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

        if (id != null) id.unmarshal(marshaller, descriptorsObj);
        if (success != null) {
            for (Operation obj : success) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements InvokeCommandBuilder {
        private Condition condition;

        private List<Operation> failure;

        private CommandId id;

        private HybridTimestamp initiatorTime;

        private HybridTimestamp safeTime;

        private List<Operation> success;

        @Override
        public InvokeCommandBuilder condition(Condition condition) {
            Objects.requireNonNull(condition, "condition is not marked @Nullable");
            this.condition = condition;
            return this;
        }

        @Override
        public InvokeCommandBuilder failure(List<Operation> failure) {
            Objects.requireNonNull(failure, "failure is not marked @Nullable");
            this.failure = failure;
            return this;
        }

        @Override
        public InvokeCommandBuilder id(CommandId id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public InvokeCommandBuilder initiatorTime(HybridTimestamp initiatorTime) {
            Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable");
            this.initiatorTime = initiatorTime;
            return this;
        }

        @Override
        public InvokeCommandBuilder safeTime(HybridTimestamp safeTime) {
            this.safeTime = safeTime;
            return this;
        }

        @Override
        public InvokeCommandBuilder success(List<Operation> success) {
            Objects.requireNonNull(success, "success is not marked @Nullable");
            this.success = success;
            return this;
        }

        @Override
        public Condition condition() {
            return condition;
        }

        @Override
        public List<Operation> failure() {
            return failure;
        }

        @Override
        public CommandId id() {
            return id;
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
        public List<Operation> success() {
            return success;
        }

        @Override
        public InvokeCommand build() {
            return new InvokeCommandImpl(Objects.requireNonNull(condition, "condition is not marked @Nullable"), Objects.requireNonNull(failure, "failure is not marked @Nullable"), Objects.requireNonNull(id, "id is not marked @Nullable"), Objects.requireNonNull(initiatorTime, "initiatorTime is not marked @Nullable"), safeTime, Objects.requireNonNull(success, "success is not marked @Nullable"));
        }
    }
}
