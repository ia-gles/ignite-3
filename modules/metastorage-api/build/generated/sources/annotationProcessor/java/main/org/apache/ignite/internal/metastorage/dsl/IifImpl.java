package org.apache.ignite.internal.metastorage.dsl;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class IifImpl implements Iif, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 8;

    @IgniteToStringInclude
    private final Statement andThen;

    @IgniteToStringInclude
    private final Condition condition;

    @IgniteToStringInclude
    private final Statement orElse;

    private IifImpl(Statement andThen, Condition condition, Statement orElse) {
        this.andThen = andThen;
        this.condition = condition;
        this.orElse = orElse;
    }

    @Override
    public Statement andThen() {
        return andThen;
    }

    @Override
    public Condition condition() {
        return condition;
    }

    @Override
    public Statement orElse() {
        return orElse;
    }

    @Override
    public MessageSerializer serializer() {
        return IifSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(IifImpl.class, this);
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
        var otherMessage = (IifImpl)other;
        return Objects.equals(this.andThen, otherMessage.andThen) && Objects.equals(this.condition, otherMessage.condition) && Objects.equals(this.orElse, otherMessage.orElse);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.andThen, this.condition, this.orElse);
        return result;
    }

    @Override
    public IifImpl clone() {
        try {
            return (IifImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static IifBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (andThen != null) andThen.prepareMarshal(usedDescriptors, marshaller);
        if (condition != null) condition.prepareMarshal(usedDescriptors, marshaller);
        if (orElse != null) orElse.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (andThen != null) andThen.unmarshal(marshaller, descriptorsObj);
        if (condition != null) condition.unmarshal(marshaller, descriptorsObj);
        if (orElse != null) orElse.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements IifBuilder {
        private Statement andThen;

        private Condition condition;

        private Statement orElse;

        @Override
        public IifBuilder andThen(Statement andThen) {
            Objects.requireNonNull(andThen, "andThen is not marked @Nullable");
            this.andThen = andThen;
            return this;
        }

        @Override
        public IifBuilder condition(Condition condition) {
            Objects.requireNonNull(condition, "condition is not marked @Nullable");
            this.condition = condition;
            return this;
        }

        @Override
        public IifBuilder orElse(Statement orElse) {
            Objects.requireNonNull(orElse, "orElse is not marked @Nullable");
            this.orElse = orElse;
            return this;
        }

        @Override
        public Statement andThen() {
            return andThen;
        }

        @Override
        public Condition condition() {
            return condition;
        }

        @Override
        public Statement orElse() {
            return orElse;
        }

        @Override
        public Iif build() {
            return new IifImpl(Objects.requireNonNull(andThen, "andThen is not marked @Nullable"), Objects.requireNonNull(condition, "condition is not marked @Nullable"), Objects.requireNonNull(orElse, "orElse is not marked @Nullable"));
        }
    }
}
