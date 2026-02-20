package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LearnersOpResponseImpl implements CliRequests.LearnersOpResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1016;

    @IgniteToStringInclude
    private final Collection<String> newLearnersList;

    @IgniteToStringInclude
    private final Collection<String> oldLearnersList;

    private LearnersOpResponseImpl(Collection<String> newLearnersList,
            Collection<String> oldLearnersList) {
        this.newLearnersList = newLearnersList;
        this.oldLearnersList = oldLearnersList;
    }

    @Override
    public Collection<String> newLearnersList() {
        return newLearnersList;
    }

    @Override
    public Collection<String> oldLearnersList() {
        return oldLearnersList;
    }

    @Override
    public MessageSerializer serializer() {
        return LearnersOpResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LearnersOpResponseImpl.class, this);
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
        var otherMessage = (LearnersOpResponseImpl)other;
        return Objects.equals(this.newLearnersList, otherMessage.newLearnersList) && Objects.equals(this.oldLearnersList, otherMessage.oldLearnersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.newLearnersList, this.oldLearnersList);
        return result;
    }

    @Override
    public LearnersOpResponseImpl clone() {
        try {
            return (LearnersOpResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LearnersOpResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements LearnersOpResponseBuilder {
        private Collection<String> newLearnersList;

        private Collection<String> oldLearnersList;

        @Override
        public LearnersOpResponseBuilder newLearnersList(Collection<String> newLearnersList) {
            Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable");
            this.newLearnersList = newLearnersList;
            return this;
        }

        @Override
        public LearnersOpResponseBuilder oldLearnersList(Collection<String> oldLearnersList) {
            this.oldLearnersList = oldLearnersList;
            return this;
        }

        @Override
        public Collection<String> newLearnersList() {
            return newLearnersList;
        }

        @Override
        public Collection<String> oldLearnersList() {
            return oldLearnersList;
        }

        @Override
        public CliRequests.LearnersOpResponse build() {
            return new LearnersOpResponseImpl(Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable"), oldLearnersList);
        }
    }
}
