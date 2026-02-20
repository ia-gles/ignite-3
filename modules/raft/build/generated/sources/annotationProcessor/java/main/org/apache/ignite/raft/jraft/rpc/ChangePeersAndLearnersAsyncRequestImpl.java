package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collection;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ChangePeersAndLearnersAsyncRequestImpl implements CliRequests.ChangePeersAndLearnersAsyncRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1017;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final Collection<String> newLearnersList;

    @IgniteToStringInclude
    private final Collection<String> newPeersList;

    @IgniteToStringInclude
    private final Long term;

    private ChangePeersAndLearnersAsyncRequestImpl(String groupId, String leaderId,
            Collection<String> newLearnersList, Collection<String> newPeersList, Long term) {
        this.groupId = groupId;
        this.leaderId = leaderId;
        this.newLearnersList = newLearnersList;
        this.newPeersList = newPeersList;
        this.term = term;
    }

    @Override
    public String groupId() {
        return groupId;
    }

    @Override
    public String leaderId() {
        return leaderId;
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
    public Long term() {
        return term;
    }

    @Override
    public MessageSerializer serializer() {
        return ChangePeersAndLearnersAsyncRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ChangePeersAndLearnersAsyncRequestImpl.class, this);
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
        var otherMessage = (ChangePeersAndLearnersAsyncRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.leaderId, otherMessage.leaderId) && Objects.equals(this.newLearnersList, otherMessage.newLearnersList) && Objects.equals(this.newPeersList, otherMessage.newPeersList) && Objects.equals(this.term, otherMessage.term);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.leaderId, this.newLearnersList, this.newPeersList, this.term);
        return result;
    }

    @Override
    public ChangePeersAndLearnersAsyncRequestImpl clone() {
        try {
            return (ChangePeersAndLearnersAsyncRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ChangePeersAndLearnersAsyncRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ChangePeersAndLearnersAsyncRequestBuilder {
        private String groupId;

        private String leaderId;

        private Collection<String> newLearnersList;

        private Collection<String> newPeersList;

        private Long term;

        @Override
        public ChangePeersAndLearnersAsyncRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncRequestBuilder leaderId(String leaderId) {
            Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable");
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncRequestBuilder newLearnersList(
                Collection<String> newLearnersList) {
            Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable");
            this.newLearnersList = newLearnersList;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncRequestBuilder newPeersList(
                Collection<String> newPeersList) {
            Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable");
            this.newPeersList = newPeersList;
            return this;
        }

        @Override
        public ChangePeersAndLearnersAsyncRequestBuilder term(Long term) {
            Objects.requireNonNull(term, "term is not marked @Nullable");
            this.term = term;
            return this;
        }

        @Override
        public String groupId() {
            return groupId;
        }

        @Override
        public String leaderId() {
            return leaderId;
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
        public Long term() {
            return term;
        }

        @Override
        public CliRequests.ChangePeersAndLearnersAsyncRequest build() {
            return new ChangePeersAndLearnersAsyncRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable"), Objects.requireNonNull(newLearnersList, "newLearnersList is not marked @Nullable"), Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable"), Objects.requireNonNull(term, "term is not marked @Nullable"));
        }
    }
}
