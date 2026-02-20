package org.apache.ignite.internal.metastorage.dsl;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class UpdateImpl implements Update, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private final List<Operation> operations;

    @IgniteToStringInclude
    private final StatementResult result;

    private UpdateImpl(List<Operation> operations, StatementResult result) {
        this.operations = operations;
        this.result = result;
    }

    @Override
    public List<Operation> operations() {
        return operations;
    }

    @Override
    public StatementResult result() {
        return result;
    }

    @Override
    public MessageSerializer serializer() {
        return UpdateSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(UpdateImpl.class, this);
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
        var otherMessage = (UpdateImpl)other;
        return Objects.equals(this.operations, otherMessage.operations) && Objects.equals(this.result, otherMessage.result);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.operations, this.result);
        return result;
    }

    @Override
    public UpdateImpl clone() {
        try {
            return (UpdateImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static UpdateBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (operations != null) {
            for (Operation obj : operations) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

        if (result != null) result.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (operations != null) {
            for (Operation obj : operations) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

        if (result != null) result.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements UpdateBuilder {
        private List<Operation> operations;

        private StatementResult result;

        @Override
        public UpdateBuilder operations(List<Operation> operations) {
            Objects.requireNonNull(operations, "operations is not marked @Nullable");
            this.operations = operations;
            return this;
        }

        @Override
        public UpdateBuilder result(StatementResult result) {
            Objects.requireNonNull(result, "result is not marked @Nullable");
            this.result = result;
            return this;
        }

        @Override
        public List<Operation> operations() {
            return operations;
        }

        @Override
        public StatementResult result() {
            return result;
        }

        @Override
        public Update build() {
            return new UpdateImpl(Objects.requireNonNull(operations, "operations is not marked @Nullable"), Objects.requireNonNull(result, "result is not marked @Nullable"));
        }
    }
}
