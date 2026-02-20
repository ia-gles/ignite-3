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

public class RemoveLearnersRequestImpl implements CliRequests.RemoveLearnersRequest, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1014;

    @IgniteToStringInclude
    private final String groupId;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final Collection<String> learnersList;

    private RemoveLearnersRequestImpl(String groupId, String leaderId,
            Collection<String> learnersList) {
        this.groupId = groupId;
        this.leaderId = leaderId;
        this.learnersList = learnersList;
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
    public Collection<String> learnersList() {
        return learnersList;
    }

    @Override
    public MessageSerializer serializer() {
        return RemoveLearnersRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RemoveLearnersRequestImpl.class, this);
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
        var otherMessage = (RemoveLearnersRequestImpl)other;
        return Objects.equals(this.groupId, otherMessage.groupId) && Objects.equals(this.leaderId, otherMessage.leaderId) && Objects.equals(this.learnersList, otherMessage.learnersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.groupId, this.leaderId, this.learnersList);
        return result;
    }

    @Override
    public RemoveLearnersRequestImpl clone() {
        try {
            return (RemoveLearnersRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RemoveLearnersRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RemoveLearnersRequestBuilder {
        private String groupId;

        private String leaderId;

        private Collection<String> learnersList;

        @Override
        public RemoveLearnersRequestBuilder groupId(String groupId) {
            Objects.requireNonNull(groupId, "groupId is not marked @Nullable");
            this.groupId = groupId;
            return this;
        }

        @Override
        public RemoveLearnersRequestBuilder leaderId(String leaderId) {
            Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable");
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public RemoveLearnersRequestBuilder learnersList(Collection<String> learnersList) {
            Objects.requireNonNull(learnersList, "learnersList is not marked @Nullable");
            this.learnersList = learnersList;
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
        public Collection<String> learnersList() {
            return learnersList;
        }

        @Override
        public CliRequests.RemoveLearnersRequest build() {
            return new RemoveLearnersRequestImpl(Objects.requireNonNull(groupId, "groupId is not marked @Nullable"), Objects.requireNonNull(leaderId, "leaderId is not marked @Nullable"), Objects.requireNonNull(learnersList, "learnersList is not marked @Nullable"));
        }
    }
}
