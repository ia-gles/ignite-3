package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ReadIndexResponseImpl implements RpcRequests.ReadIndexResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3013;

    @IgniteToStringInclude
    private final long index;

    @IgniteToStringInclude
    private final boolean success;

    private ReadIndexResponseImpl(long index, boolean success) {
        this.index = index;
        this.success = success;
    }

    @Override
    public long index() {
        return index;
    }

    @Override
    public boolean success() {
        return success;
    }

    @Override
    public MessageSerializer serializer() {
        return ReadIndexResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ReadIndexResponseImpl.class, this);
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
        var otherMessage = (ReadIndexResponseImpl)other;
        return this.index == otherMessage.index && this.success == otherMessage.success;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.index, this.success);
        return result;
    }

    @Override
    public ReadIndexResponseImpl clone() {
        try {
            return (ReadIndexResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ReadIndexResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ReadIndexResponseBuilder {
        private long index;

        private boolean success;

        @Override
        public ReadIndexResponseBuilder index(long index) {
            this.index = index;
            return this;
        }

        @Override
        public ReadIndexResponseBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        @Override
        public long index() {
            return index;
        }

        @Override
        public boolean success() {
            return success;
        }

        @Override
        public RpcRequests.ReadIndexResponse build() {
            return new ReadIndexResponseImpl(index, success);
        }
    }
}
