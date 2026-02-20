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

public class RemovePeerResponseImpl implements CliRequests.RemovePeerResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1003;

    @IgniteToStringInclude
    private final Collection<String> newPeersList;

    @IgniteToStringInclude
    private final Collection<String> oldPeersList;

    private RemovePeerResponseImpl(Collection<String> newPeersList,
            Collection<String> oldPeersList) {
        this.newPeersList = newPeersList;
        this.oldPeersList = oldPeersList;
    }

    @Override
    public Collection<String> newPeersList() {
        return newPeersList;
    }

    @Override
    public Collection<String> oldPeersList() {
        return oldPeersList;
    }

    @Override
    public MessageSerializer serializer() {
        return RemovePeerResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(RemovePeerResponseImpl.class, this);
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
        var otherMessage = (RemovePeerResponseImpl)other;
        return Objects.equals(this.newPeersList, otherMessage.newPeersList) && Objects.equals(this.oldPeersList, otherMessage.oldPeersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.newPeersList, this.oldPeersList);
        return result;
    }

    @Override
    public RemovePeerResponseImpl clone() {
        try {
            return (RemovePeerResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static RemovePeerResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements RemovePeerResponseBuilder {
        private Collection<String> newPeersList;

        private Collection<String> oldPeersList;

        @Override
        public RemovePeerResponseBuilder newPeersList(Collection<String> newPeersList) {
            Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable");
            this.newPeersList = newPeersList;
            return this;
        }

        @Override
        public RemovePeerResponseBuilder oldPeersList(Collection<String> oldPeersList) {
            this.oldPeersList = oldPeersList;
            return this;
        }

        @Override
        public Collection<String> newPeersList() {
            return newPeersList;
        }

        @Override
        public Collection<String> oldPeersList() {
            return oldPeersList;
        }

        @Override
        public CliRequests.RemovePeerResponse build() {
            return new RemovePeerResponseImpl(Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable"), oldPeersList);
        }
    }
}
