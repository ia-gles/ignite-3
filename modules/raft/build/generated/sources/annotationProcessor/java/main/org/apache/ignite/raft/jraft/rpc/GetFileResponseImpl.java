package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetFileResponseImpl implements RpcRequests.GetFileResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3011;

    @IgniteToStringInclude
    private final ByteBuffer data;

    @IgniteToStringInclude
    private final boolean eof;

    @IgniteToStringInclude
    private final long readSize;

    private GetFileResponseImpl(ByteBuffer data, boolean eof, long readSize) {
        this.data = data;
        this.eof = eof;
        this.readSize = readSize;
    }

    @Override
    public ByteBuffer data() {
        return data;
    }

    @Override
    public boolean eof() {
        return eof;
    }

    @Override
    public long readSize() {
        return readSize;
    }

    @Override
    public MessageSerializer serializer() {
        return GetFileResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetFileResponseImpl.class, this);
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
        var otherMessage = (GetFileResponseImpl)other;
        return Objects.equals(this.data, otherMessage.data) && this.eof == otherMessage.eof && this.readSize == otherMessage.readSize;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.eof, this.readSize, this.data);
        return result;
    }

    @Override
    public GetFileResponseImpl clone() {
        try {
            return (GetFileResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetFileResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetFileResponseBuilder {
        private ByteBuffer data;

        private boolean eof;

        private long readSize;

        @Override
        public GetFileResponseBuilder data(ByteBuffer data) {
            Objects.requireNonNull(data, "data is not marked @Nullable");
            this.data = data;
            return this;
        }

        @Override
        public GetFileResponseBuilder eof(boolean eof) {
            this.eof = eof;
            return this;
        }

        @Override
        public GetFileResponseBuilder readSize(long readSize) {
            this.readSize = readSize;
            return this;
        }

        @Override
        public ByteBuffer data() {
            return data;
        }

        @Override
        public boolean eof() {
            return eof;
        }

        @Override
        public long readSize() {
            return readSize;
        }

        @Override
        public RpcRequests.GetFileResponse build() {
            return new GetFileResponseImpl(Objects.requireNonNull(data, "data is not marked @Nullable"), eof, readSize);
        }
    }
}
