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

public class GetPeersResponseImpl implements CliRequests.GetPeersResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1012;

    @IgniteToStringInclude
    private final Collection<String> learnersList;

    @IgniteToStringInclude
    private final Collection<String> peersList;

    private GetPeersResponseImpl(Collection<String> learnersList, Collection<String> peersList) {
        this.learnersList = learnersList;
        this.peersList = peersList;
    }

    @Override
    public Collection<String> learnersList() {
        return learnersList;
    }

    @Override
    public Collection<String> peersList() {
        return peersList;
    }

    @Override
    public MessageSerializer serializer() {
        return GetPeersResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetPeersResponseImpl.class, this);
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
        var otherMessage = (GetPeersResponseImpl)other;
        return Objects.equals(this.learnersList, otherMessage.learnersList) && Objects.equals(this.peersList, otherMessage.peersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.learnersList, this.peersList);
        return result;
    }

    @Override
    public GetPeersResponseImpl clone() {
        try {
            return (GetPeersResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetPeersResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetPeersResponseBuilder {
        private Collection<String> learnersList;

        private Collection<String> peersList;

        @Override
        public GetPeersResponseBuilder learnersList(Collection<String> learnersList) {
            Objects.requireNonNull(learnersList, "learnersList is not marked @Nullable");
            this.learnersList = learnersList;
            return this;
        }

        @Override
        public GetPeersResponseBuilder peersList(Collection<String> peersList) {
            Objects.requireNonNull(peersList, "peersList is not marked @Nullable");
            this.peersList = peersList;
            return this;
        }

        @Override
        public Collection<String> learnersList() {
            return learnersList;
        }

        @Override
        public Collection<String> peersList() {
            return peersList;
        }

        @Override
        public CliRequests.GetPeersResponse build() {
            return new GetPeersResponseImpl(Objects.requireNonNull(learnersList, "learnersList is not marked @Nullable"), Objects.requireNonNull(peersList, "peersList is not marked @Nullable"));
        }
    }
}
