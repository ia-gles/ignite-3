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

public class SnapshotMetaImpl implements RaftOutter.SnapshotMeta, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 2001;

    @IgniteToStringInclude
    private final long cfgIndex;

    @IgniteToStringInclude
    private final long cfgTerm;

    @IgniteToStringInclude
    private final long lastIncludedIndex;

    @IgniteToStringInclude
    private final long lastIncludedTerm;

    @IgniteToStringInclude
    private final Collection<String> learnersList;

    @IgniteToStringInclude
    private final Collection<String> oldLearnersList;

    @IgniteToStringInclude
    private final Collection<String> oldPeersList;

    @IgniteToStringInclude
    private final Collection<String> peersList;

    private SnapshotMetaImpl(long cfgIndex, long cfgTerm, long lastIncludedIndex,
            long lastIncludedTerm, Collection<String> learnersList,
            Collection<String> oldLearnersList, Collection<String> oldPeersList,
            Collection<String> peersList) {
        this.cfgIndex = cfgIndex;
        this.cfgTerm = cfgTerm;
        this.lastIncludedIndex = lastIncludedIndex;
        this.lastIncludedTerm = lastIncludedTerm;
        this.learnersList = learnersList;
        this.oldLearnersList = oldLearnersList;
        this.oldPeersList = oldPeersList;
        this.peersList = peersList;
    }

    @Override
    public long cfgIndex() {
        return cfgIndex;
    }

    @Override
    public long cfgTerm() {
        return cfgTerm;
    }

    @Override
    public long lastIncludedIndex() {
        return lastIncludedIndex;
    }

    @Override
    public long lastIncludedTerm() {
        return lastIncludedTerm;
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
    public MessageSerializer serializer() {
        return SnapshotMetaSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotMetaImpl.class, this);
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
        var otherMessage = (SnapshotMetaImpl)other;
        return Objects.equals(this.learnersList, otherMessage.learnersList) && Objects.equals(this.oldLearnersList, otherMessage.oldLearnersList) && Objects.equals(this.oldPeersList, otherMessage.oldPeersList) && Objects.equals(this.peersList, otherMessage.peersList) && this.cfgIndex == otherMessage.cfgIndex && this.cfgTerm == otherMessage.cfgTerm && this.lastIncludedIndex == otherMessage.lastIncludedIndex && this.lastIncludedTerm == otherMessage.lastIncludedTerm;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.cfgIndex, this.cfgTerm, this.lastIncludedIndex, this.lastIncludedTerm, this.learnersList, this.oldLearnersList, this.oldPeersList, this.peersList);
        return result;
    }

    @Override
    public SnapshotMetaImpl clone() {
        try {
            return (SnapshotMetaImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotMetaBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SnapshotMetaBuilder {
        private long cfgIndex;

        private long cfgTerm;

        private long lastIncludedIndex;

        private long lastIncludedTerm;

        private Collection<String> learnersList;

        private Collection<String> oldLearnersList;

        private Collection<String> oldPeersList;

        private Collection<String> peersList;

        @Override
        public SnapshotMetaBuilder cfgIndex(long cfgIndex) {
            this.cfgIndex = cfgIndex;
            return this;
        }

        @Override
        public SnapshotMetaBuilder cfgTerm(long cfgTerm) {
            this.cfgTerm = cfgTerm;
            return this;
        }

        @Override
        public SnapshotMetaBuilder lastIncludedIndex(long lastIncludedIndex) {
            this.lastIncludedIndex = lastIncludedIndex;
            return this;
        }

        @Override
        public SnapshotMetaBuilder lastIncludedTerm(long lastIncludedTerm) {
            this.lastIncludedTerm = lastIncludedTerm;
            return this;
        }

        @Override
        public SnapshotMetaBuilder learnersList(Collection<String> learnersList) {
            this.learnersList = learnersList;
            return this;
        }

        @Override
        public SnapshotMetaBuilder oldLearnersList(Collection<String> oldLearnersList) {
            this.oldLearnersList = oldLearnersList;
            return this;
        }

        @Override
        public SnapshotMetaBuilder oldPeersList(Collection<String> oldPeersList) {
            this.oldPeersList = oldPeersList;
            return this;
        }

        @Override
        public SnapshotMetaBuilder peersList(Collection<String> peersList) {
            this.peersList = peersList;
            return this;
        }

        @Override
        public long cfgIndex() {
            return cfgIndex;
        }

        @Override
        public long cfgTerm() {
            return cfgTerm;
        }

        @Override
        public long lastIncludedIndex() {
            return lastIncludedIndex;
        }

        @Override
        public long lastIncludedTerm() {
            return lastIncludedTerm;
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
        public RaftOutter.SnapshotMeta build() {
            return new SnapshotMetaImpl(cfgIndex, cfgTerm, lastIncludedIndex, lastIncludedTerm, learnersList, oldLearnersList, oldPeersList, peersList);
        }
    }
}
