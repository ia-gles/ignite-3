package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class InstallSnapshotResponseImpl implements RpcRequests.InstallSnapshotResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3003;

    @IgniteToStringInclude
    private final boolean success;

    @IgniteToStringInclude
    private final long term;

    private InstallSnapshotResponseImpl(boolean success, long term) {
        this.success = success;
        this.term = term;
    }

    @Override
    public boolean success() {
        return success;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public MessageSerializer serializer() {
        return InstallSnapshotResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InstallSnapshotResponseImpl.class, this);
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
        var otherMessage = (InstallSnapshotResponseImpl)other;
        return this.success == otherMessage.success && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.success, this.term);
        return result;
    }

    @Override
    public InstallSnapshotResponseImpl clone() {
        try {
            return (InstallSnapshotResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InstallSnapshotResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements InstallSnapshotResponseBuilder {
        private boolean success;

        private long term;

        @Override
        public InstallSnapshotResponseBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        @Override
        public InstallSnapshotResponseBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public boolean success() {
            return success;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public RpcRequests.InstallSnapshotResponse build() {
            return new InstallSnapshotResponseImpl(success, term);
        }
    }
}
