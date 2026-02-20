package org.apache.ignite.raft.jraft.entity;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class StablePBMetaImpl implements LocalStorageOutter.StablePBMeta, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2003;

    @IgniteToStringInclude
    private final long term;

    @IgniteToStringInclude
    private final String votedFor;

    private StablePBMetaImpl(long term, String votedFor) {
        this.term = term;
        this.votedFor = votedFor;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public String votedFor() {
        return votedFor;
    }

    @Override
    public MessageSerializer serializer() {
        return StablePBMetaSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StablePBMetaImpl.class, this);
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
        var otherMessage = (StablePBMetaImpl)other;
        return Objects.equals(this.votedFor, otherMessage.votedFor) && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.term, this.votedFor);
        return result;
    }

    @Override
    public StablePBMetaImpl clone() {
        try {
            return (StablePBMetaImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StablePBMetaBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StablePBMetaBuilder {
        private long term;

        private String votedFor;

        @Override
        public StablePBMetaBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public StablePBMetaBuilder votedFor(String votedFor) {
            Objects.requireNonNull(votedFor, "votedFor is not marked @Nullable");
            this.votedFor = votedFor;
            return this;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public String votedFor() {
            return votedFor;
        }

        @Override
        public LocalStorageOutter.StablePBMeta build() {
            return new StablePBMetaImpl(term, Objects.requireNonNull(votedFor, "votedFor is not marked @Nullable"));
        }
    }
}
