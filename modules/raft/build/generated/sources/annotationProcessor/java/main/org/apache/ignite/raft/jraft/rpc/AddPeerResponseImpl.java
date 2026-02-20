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

public class AddPeerResponseImpl implements CliRequests.AddPeerResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1001;

    @IgniteToStringInclude
    private final Collection<String> newPeersList;

    @IgniteToStringInclude
    private final Collection<String> oldPeersList;

    private AddPeerResponseImpl(Collection<String> newPeersList, Collection<String> oldPeersList) {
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
        return AddPeerResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(AddPeerResponseImpl.class, this);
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
        var otherMessage = (AddPeerResponseImpl)other;
        return Objects.equals(this.newPeersList, otherMessage.newPeersList) && Objects.equals(this.oldPeersList, otherMessage.oldPeersList);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.newPeersList, this.oldPeersList);
        return result;
    }

    @Override
    public AddPeerResponseImpl clone() {
        try {
            return (AddPeerResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static AddPeerResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements AddPeerResponseBuilder {
        private Collection<String> newPeersList;

        private Collection<String> oldPeersList;

        @Override
        public AddPeerResponseBuilder newPeersList(Collection<String> newPeersList) {
            Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable");
            this.newPeersList = newPeersList;
            return this;
        }

        @Override
        public AddPeerResponseBuilder oldPeersList(Collection<String> oldPeersList) {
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
        public CliRequests.AddPeerResponse build() {
            return new AddPeerResponseImpl(Objects.requireNonNull(newPeersList, "newPeersList is not marked @Nullable"), oldPeersList);
        }
    }
}
