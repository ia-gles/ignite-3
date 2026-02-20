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

public class StatementResultImpl implements StatementResult, Cloneable {
    public static final short GROUP_TYPE = 222;

    public static final short TYPE = 6;

    @IgniteToStringInclude
    private final ByteBuffer result;

    private StatementResultImpl(ByteBuffer result) {
        this.result = result;
    }

    @Override
    public ByteBuffer result() {
        return result;
    }

    @Override
    public MessageSerializer serializer() {
        return StatementResultSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StatementResultImpl.class, this);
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
        var otherMessage = (StatementResultImpl)other;
        return Objects.equals(this.result, otherMessage.result);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result);
        return result;
    }

    @Override
    public StatementResultImpl clone() {
        try {
            return (StatementResultImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StatementResultBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StatementResultBuilder {
        private ByteBuffer result;

        @Override
        public StatementResultBuilder result(ByteBuffer result) {
            Objects.requireNonNull(result, "result is not marked @Nullable");
            this.result = result;
            return this;
        }

        @Override
        public ByteBuffer result() {
            return result;
        }

        @Override
        public StatementResult build() {
            return new StatementResultImpl(Objects.requireNonNull(result, "result is not marked @Nullable"));
        }
    }
}
