package org.apache.ignite.internal.disaster.system.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class BecomeMetastorageLeaderMessageImpl implements BecomeMetastorageLeaderMessage, Cloneable {
    public static final short GROUP_TYPE = 15;

    public static final short TYPE = 4;

    @IgniteToStringInclude
    private final Set<String> targetVotingSet;

    @IgniteToStringInclude
    private final long termBeforeChange;

    private BecomeMetastorageLeaderMessageImpl(Set<String> targetVotingSet, long termBeforeChange) {
        this.targetVotingSet = targetVotingSet;
        this.termBeforeChange = termBeforeChange;
    }

    @Override
    public Set<String> targetVotingSet() {
        return targetVotingSet;
    }

    @Override
    public long termBeforeChange() {
        return termBeforeChange;
    }

    @Override
    public MessageSerializer serializer() {
        return BecomeMetastorageLeaderMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(BecomeMetastorageLeaderMessageImpl.class, this);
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
        var otherMessage = (BecomeMetastorageLeaderMessageImpl)other;
        return Objects.equals(this.targetVotingSet, otherMessage.targetVotingSet) && this.termBeforeChange == otherMessage.termBeforeChange;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.termBeforeChange, this.targetVotingSet);
        return result;
    }

    @Override
    public BecomeMetastorageLeaderMessageImpl clone() {
        try {
            return (BecomeMetastorageLeaderMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static BecomeMetastorageLeaderMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements BecomeMetastorageLeaderMessageBuilder {
        private Set<String> targetVotingSet;

        private long termBeforeChange;

        @Override
        public BecomeMetastorageLeaderMessageBuilder targetVotingSet(Set<String> targetVotingSet) {
            Objects.requireNonNull(targetVotingSet, "targetVotingSet is not marked @Nullable");
            this.targetVotingSet = targetVotingSet;
            return this;
        }

        @Override
        public BecomeMetastorageLeaderMessageBuilder termBeforeChange(long termBeforeChange) {
            this.termBeforeChange = termBeforeChange;
            return this;
        }

        @Override
        public Set<String> targetVotingSet() {
            return targetVotingSet;
        }

        @Override
        public long termBeforeChange() {
            return termBeforeChange;
        }

        @Override
        public BecomeMetastorageLeaderMessage build() {
            return new BecomeMetastorageLeaderMessageImpl(Objects.requireNonNull(targetVotingSet, "targetVotingSet is not marked @Nullable"), termBeforeChange);
        }
    }
}
