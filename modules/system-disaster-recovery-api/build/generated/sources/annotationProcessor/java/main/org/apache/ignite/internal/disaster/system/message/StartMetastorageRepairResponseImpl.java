package org.apache.ignite.internal.disaster.system.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class StartMetastorageRepairResponseImpl implements StartMetastorageRepairResponse, Cloneable {
    public static final short GROUP_TYPE = 15;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private final long raftIndex;

    @IgniteToStringInclude
    private final long raftTerm;

    private StartMetastorageRepairResponseImpl(long raftIndex, long raftTerm) {
        this.raftIndex = raftIndex;
        this.raftTerm = raftTerm;
    }

    @Override
    public long raftIndex() {
        return raftIndex;
    }

    @Override
    public long raftTerm() {
        return raftTerm;
    }

    @Override
    public MessageSerializer serializer() {
        return StartMetastorageRepairResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StartMetastorageRepairResponseImpl.class, this);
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
        var otherMessage = (StartMetastorageRepairResponseImpl)other;
        return this.raftIndex == otherMessage.raftIndex && this.raftTerm == otherMessage.raftTerm;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.raftIndex, this.raftTerm);
        return result;
    }

    @Override
    public StartMetastorageRepairResponseImpl clone() {
        try {
            return (StartMetastorageRepairResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StartMetastorageRepairResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StartMetastorageRepairResponseBuilder {
        private long raftIndex;

        private long raftTerm;

        @Override
        public StartMetastorageRepairResponseBuilder raftIndex(long raftIndex) {
            this.raftIndex = raftIndex;
            return this;
        }

        @Override
        public StartMetastorageRepairResponseBuilder raftTerm(long raftTerm) {
            this.raftTerm = raftTerm;
            return this;
        }

        @Override
        public long raftIndex() {
            return raftIndex;
        }

        @Override
        public long raftTerm() {
            return raftTerm;
        }

        @Override
        public StartMetastorageRepairResponse build() {
            return new StartMetastorageRepairResponseImpl(raftIndex, raftTerm);
        }
    }
}
