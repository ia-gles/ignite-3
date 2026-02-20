package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class RevisionConditionImpl implements SimpleCondition.RevisionCondition, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final ByteBuffer key;

    @IgniteToStringInclude
    private final long revision;

    @IgniteToStringInclude
    private final ConditionType type;

    private RevisionConditionImpl(ByteBuffer key, long revision, ConditionType type) {
        this.key = key;
        this.revision = revision;
        this.type = type;
    }

    @Override
    public ByteBuffer key() {
        return key;
    }

    @Override
    public long revision() {
        return revision;
    }

    @Override
    public ConditionType type() {
        return type;
    }

    @Override
    public MessageSerializer serializer() {
        return RevisionConditionSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RevisionConditionImpl.class, this);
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
        var otherMessage = (RevisionConditionImpl)other;
        return Objects.equals(this.key, otherMessage.key) && Objects.equals(this.type, otherMessage.type) && this.revision == otherMessage.revision;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.revision, this.key, this.type);
        return result;
    }

    @Override
    public RevisionConditionImpl clone() {
        try {
            return (RevisionConditionImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RevisionConditionBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RevisionConditionBuilder {
        private ByteBuffer key;

        private long revision;

        private ConditionType type;

        @Override
        public RevisionConditionBuilder key(ByteBuffer key) {
            Objects.requireNonNull(key, "key is not marked @Nullable");
            this.key = key;
            return this;
        }

        @Override
        public RevisionConditionBuilder revision(long revision) {
            this.revision = revision;
            return this;
        }

        @Override
        public RevisionConditionBuilder type(ConditionType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public ByteBuffer key() {
            return key;
        }

        @Override
        public long revision() {
            return revision;
        }

        @Override
        public ConditionType type() {
            return type;
        }

        @Override
        public SimpleCondition.RevisionCondition build() {
            return new RevisionConditionImpl(Objects.requireNonNull(key, "key is not marked @Nullable"), revision, Objects.requireNonNull(type, "type is not marked @Nullable"));
        }
    }
}
