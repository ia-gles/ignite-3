package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class PingRequestImpl implements RpcRequests.PingRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3000;

    @IgniteToStringInclude
    private final long sendTimestamp;

    private PingRequestImpl(long sendTimestamp) {
        this.sendTimestamp = sendTimestamp;
    }

    @Override
    public long sendTimestamp() {
        return sendTimestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return PingRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(PingRequestImpl.class, this);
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
        var otherMessage = (PingRequestImpl)other;
        return this.sendTimestamp == otherMessage.sendTimestamp;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.sendTimestamp);
        return result;
    }

    @Override
    public PingRequestImpl clone() {
        try {
            return (PingRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static PingRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements PingRequestBuilder {
        private long sendTimestamp;

        @Override
        public PingRequestBuilder sendTimestamp(long sendTimestamp) {
            this.sendTimestamp = sendTimestamp;
            return this;
        }

        @Override
        public long sendTimestamp() {
            return sendTimestamp;
        }

        @Override
        public RpcRequests.PingRequest build() {
            return new PingRequestImpl(sendTimestamp);
        }
    }
}
