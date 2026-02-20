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

public class ChangePeersAndLearnersAsyncResponseImpl implements CliRequests.ChangePeersAndLearnersAsyncResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1018;

    @IgniteToStringInclude
    private final Collection<String> newLearnersList;

    @IgniteToStringInclude
    private final Collection<String> newPeersList;

    @IgniteToStringInclude
    private final Collection<String> oldLearnersList;

    @IgniteToStringInclude
    private final Collection<String> oldPeersList;

    private ChangePeersAndLearnersAsyncResponseImpl(Collection<String> newLearnersList,
            Collection<String> newPeersList, Collection<String> oldLearnersList,
            Collection<String> oldPeersList) {
        this.newLearnersList = newLearnersList;
        this.newPeersList = newPeersList;
        this.oldLearnersList = oldLearnersList;
        this.oldPeersList = oldPeersList;
    }

    @Override
    public Collection<String> newLearnersList() {
        return newLearnersList;
    }

    @Override
    public Collection<String> newPeersList() {
        return newPeersList;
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
    public MessageSerializer serializer() {
        return ChangePeersAndLearnersAsyncResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ChangePeersAndLearnersAsyncResponseImpl.class, this);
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
        var otherMessage = (ChangePeersAndLearnersAsyncResponseImpl)other;
        return Objects.equals(this.newLearnersList, otherMessage.newLearnersList) && Objects.equals(this.newPeersList, otherMessage.newPeersList) && Objects.equals(this.oldLearnersList, otherMessage.oldLearnersList) && Objects.equals(this.oldPeersList, otherMessage.oldPeersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.newLearnersList, this.newPeersList, this.oldLearnersList, this.oldPeersList);
        return result;
    }

    @Override
    public ChangePeersAndLearnersAsyncResponseImpl clone() {
        try {
            return (ChangePeersAndLearnersAsyncResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ChangePeersAndLearnersAsyncResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ChangePeersAndLearnersAsyncResponseBuilder {
        private Collection<String> newLearnersList;

        private Collection<String> newPeersList;

        private Collection<String> oldLearnersList;

        private Collection<String> oldPeersList;

        @Override
        public ChangePeersAndLearnersAsyncResponseBuilder newLearnersList(
                Collection<String> newLearnersList) {
            Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable");
            this.newLearnersList = newLearnersList;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncResponseBuilder newPeersList(
                Collection<String> newPeersList) {
            Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable");
            this.newPeersList = newPeersList;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncResponseBuilder oldLearnersList(
                Collection<String> oldLearnersList) {
            Objects.requireNonNull(oldLearnersList, "oldLearnersList is not marked @Nullable");
            this.oldLearnersList = oldLearnersList;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncResponseBuilder oldPeersList(
                Collection<String> oldPeersList) {
            Objects.requireNonNull(oldPeersList, "oldPeersList is not marked @Nullable");
            this.oldPeersList = oldPeersList;
            return this;
        }

        @Override
        public Collection<String> newLearnersList() {
            return newLearnersList;
        }

        @Override
        public Collection<String> newPeersList() {
            return newPeersList;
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
        public CliRequests.ChangePeersAndLearnersAsyncResponse build() {
            return new ChangePeersAndLearnersAsyncResponseImpl(Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable"), Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable"), Objects.requireNonNull(oldLearnersList, "oldLearnersList is not marked @Nullable"), Objects.requireNonNull(oldPeersList, "oldPeersList is not marked @Nullable"));
        }
    }
}
