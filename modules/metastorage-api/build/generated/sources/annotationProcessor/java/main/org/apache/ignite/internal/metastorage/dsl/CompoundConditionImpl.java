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

public class CompoundConditionImpl implements CompoundCondition, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private final Condition leftCondition;

    @IgniteToStringInclude
    private final Condition rightCondition;

    @IgniteToStringInclude
    private final CompoundConditionType type;

    private CompoundConditionImpl(Condition leftCondition, Condition rightCondition,
            CompoundConditionType type) {
        this.leftCondition = leftCondition;
        this.rightCondition = rightCondition;
        this.type = type;
    }

    @Override
    public Condition leftCondition() {
        return leftCondition;
    }

    @Override
    public Condition rightCondition() {
        return rightCondition;
    }

    @Override
    public CompoundConditionType type() {
        return type;
    }

    @Override
    public MessageSerializer serializer() {
        return CompoundConditionSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CompoundConditionImpl.class, this);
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
        var otherMessage = (CompoundConditionImpl)other;
        return Objects.equals(this.leftCondition, otherMessage.leftCondition) && Objects.equals(this.rightCondition, otherMessage.rightCondition) && Objects.equals(this.type, otherMessage.type);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.leftCondition, this.rightCondition, this.type);
        return result;
    }

    @Override
    public CompoundConditionImpl clone() {
        try {
            return (CompoundConditionImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CompoundConditionBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (leftCondition != null) leftCondition.prepareMarshal(usedDescriptors, marshaller);
        if (rightCondition != null) rightCondition.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (leftCondition != null) leftCondition.unmarshal(marshaller, descriptorsObj);
        if (rightCondition != null) rightCondition.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements CompoundConditionBuilder {
        private Condition leftCondition;

        private Condition rightCondition;

        private CompoundConditionType type;

        @Override
        public CompoundConditionBuilder leftCondition(Condition leftCondition) {
            Objects.requireNonNull(leftCondition, "leftCondition is not marked @Nullable");
            this.leftCondition = leftCondition;
            return this;
        }

        @Override
        public CompoundConditionBuilder rightCondition(Condition rightCondition) {
            Objects.requireNonNull(rightCondition, "rightCondition is not marked @Nullable");
            this.rightCondition = rightCondition;
            return this;
        }

        @Override
        public CompoundConditionBuilder type(CompoundConditionType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public Condition leftCondition() {
            return leftCondition;
        }

        @Override
        public Condition rightCondition() {
            return rightCondition;
        }

        @Override
        public CompoundConditionType type() {
            return type;
        }

        @Override
        public CompoundCondition build() {
            return new CompoundConditionImpl(Objects.requireNonNull(leftCondition, "leftCondition is not marked @Nullable"), Objects.requireNonNull(rightCondition, "rightCondition is not marked @Nullable"), Objects.requireNonNull(type, "type is not marked @Nullable"));
        }
    }
}
