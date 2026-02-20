package org.apache.ignite.internal.placementdriver.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class LeaseGrantedMessageResponseImpl implements LeaseGrantedMessageResponse, Cloneable {
    public static final short GROUP_TYPE = 11;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final boolean accepted;

    @IgniteToStringInclude
    private final String redirectProposal;

    private LeaseGrantedMessageResponseImpl(boolean accepted, String redirectProposal) {
        this.accepted = accepted;
        this.redirectProposal = redirectProposal;
    }

    @Override
    public boolean accepted() {
        return accepted;
    }

    @Override
    public String redirectProposal() {
        return redirectProposal;
    }

    @Override
    public MessageSerializer serializer() {
        return LeaseGrantedMessageResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(LeaseGrantedMessageResponseImpl.class, this);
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
        var otherMessage = (LeaseGrantedMessageResponseImpl)other;
        return Objects.equals(this.redirectProposal, otherMessage.redirectProposal) && this.accepted == otherMessage.accepted;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.accepted, this.redirectProposal);
        return result;
    }

    @Override
    public LeaseGrantedMessageResponseImpl clone() {
        try {
            return (LeaseGrantedMessageResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static LeaseGrantedMessageResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements LeaseGrantedMessageResponseBuilder {
        private boolean accepted;

        private String redirectProposal;

        @Override
        public LeaseGrantedMessageResponseBuilder accepted(boolean accepted) {
            this.accepted = accepted;
            return this;
        }

        @Override
        public LeaseGrantedMessageResponseBuilder redirectProposal(String redirectProposal) {
            this.redirectProposal = redirectProposal;
            return this;
        }

        @Override
        public boolean accepted() {
            return accepted;
        }

        @Override
        public String redirectProposal() {
            return redirectProposal;
        }

        @Override
        public LeaseGrantedMessageResponse build() {
            return new LeaseGrantedMessageResponseImpl(accepted, redirectProposal);
        }
    }
}
