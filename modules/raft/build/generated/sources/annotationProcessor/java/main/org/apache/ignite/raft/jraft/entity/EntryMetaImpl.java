package org.apache.ignite.raft.jraft.entity;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class EntryMetaImpl implements RaftOutter.EntryMeta, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2000;

    @IgniteToStringInclude
    private final long checksum;

    @IgniteToStringInclude
    private final long dataLen;

    @IgniteToStringInclude
    private final boolean hasChecksum;

    @IgniteToStringInclude
    private final Collection<String> learnersList;

    @IgniteToStringInclude
    private final Collection<String> oldLearnersList;

    @IgniteToStringInclude
    private final Collection<String> oldPeersList;

    @IgniteToStringInclude
    private final Collection<String> peersList;

    @IgniteToStringInclude
    private final long term;

    @IgniteToStringInclude
    private final EnumOutter.EntryType type;

    private EntryMetaImpl(long checksum, long dataLen, boolean hasChecksum,
            Collection<String> learnersList, Collection<String> oldLearnersList,
            Collection<String> oldPeersList, Collection<String> peersList, long term,
            EnumOutter.EntryType type) {
        this.checksum = checksum;
        this.dataLen = dataLen;
        this.hasChecksum = hasChecksum;
        this.learnersList = learnersList;
        this.oldLearnersList = oldLearnersList;
        this.oldPeersList = oldPeersList;
        this.peersList = peersList;
        this.term = term;
        this.type = type;
    }

    @Override
    public long checksum() {
        return checksum;
    }

    @Override
    public long dataLen() {
        return dataLen;
    }

    @Override
    public boolean hasChecksum() {
        return hasChecksum;
    }

    @Override
    public Collection<String> learnersList() {
        return learnersList;
    }

    @Override
    public Collection<String> oldLearnersList() {
        return oldLearnersList;
    }

    @Override
    public Collection<String> oldPeersList() {
        return oldPeersList;
    }

    @Override
    public Collection<String> peersList() {
        return peersList;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public EnumOutter.EntryType type() {
        return type;
    }

    @Override
    public MessageSerializer serializer() {
        return EntryMetaSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(EntryMetaImpl.class, this);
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
        var otherMessage = (EntryMetaImpl)other;
        return Objects.equals(this.learnersList, otherMessage.learnersList) && Objects.equals(this.oldLearnersList, otherMessage.oldLearnersList) && Objects.equals(this.oldPeersList, otherMessage.oldPeersList) && Objects.equals(this.peersList, otherMessage.peersList) && Objects.equals(this.type, otherMessage.type) && this.checksum == otherMessage.checksum && this.dataLen == otherMessage.dataLen && this.hasChecksum == otherMessage.hasChecksum && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.checksum, this.dataLen, this.hasChecksum, this.term, this.learnersList, this.oldLearnersList, this.oldPeersList, this.peersList, this.type);
        return result;
    }

    @Override
    public EntryMetaImpl clone() {
        try {
            return (EntryMetaImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static EntryMetaBuilder builder() {
        return new Builder();
    }

    private static class Builder implements EntryMetaBuilder {
        private long checksum;

        private long dataLen;

        private boolean hasChecksum;

        private Collection<String> learnersList;

        private Collection<String> oldLearnersList;

        private Collection<String> oldPeersList;

        private Collection<String> peersList;

        private long term;

        private EnumOutter.EntryType type;

        @Override
        public EntryMetaBuilder checksum(long checksum) {
            this.checksum = checksum;
            return this;
        }

        @Override
        public EntryMetaBuilder dataLen(long dataLen) {
            this.dataLen = dataLen;
            return this;
        }

        @Override
        public EntryMetaBuilder hasChecksum(boolean hasChecksum) {
            this.hasChecksum = hasChecksum;
            return this;
        }

        @Override
        public EntryMetaBuilder learnersList(Collection<String> learnersList) {
            this.learnersList = learnersList;
            return this;
        }

        @Override
        public EntryMetaBuilder oldLearnersList(Collection<String> oldLearnersList) {
            this.oldLearnersList = oldLearnersList;
            return this;
        }

        @Override
        public EntryMetaBuilder oldPeersList(Collection<String> oldPeersList) {
            this.oldPeersList = oldPeersList;
            return this;
        }

        @Override
        public EntryMetaBuilder peersList(Collection<String> peersList) {
            this.peersList = peersList;
            return this;
        }

        @Override
        public EntryMetaBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public EntryMetaBuilder type(EnumOutter.EntryType type) {
            Objects.requireNonNull(type, "type is not marked @Nullable");
            this.type = type;
            return this;
        }

        @Override
        public long checksum() {
            return checksum;
        }

        @Override
        public long dataLen() {
            return dataLen;
        }

        @Override
        public boolean hasChecksum() {
            return hasChecksum;
        }

        @Override
        public Collection<String> learnersList() {
            return learnersList;
        }

        @Override
        public Collection<String> oldLearnersList() {
            return oldLearnersList;
        }

        @Override
        public Collection<String> oldPeersList() {
            return oldPeersList;
        }

        @Override
        public Collection<String> peersList() {
            return peersList;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public EnumOutter.EntryType type() {
            return type;
        }

        @Override
        public RaftOutter.EntryMeta build() {
            return new EntryMetaImpl(checksum, dataLen, hasChecksum, learnersList, oldLearnersList, oldPeersList, peersList, term, Objects.requireNonNull(type, "type is not marked @Nullable"));
        }
    }
}
