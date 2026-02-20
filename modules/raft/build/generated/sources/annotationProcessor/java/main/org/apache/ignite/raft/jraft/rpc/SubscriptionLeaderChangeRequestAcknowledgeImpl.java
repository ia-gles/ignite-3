package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class SubscriptionLeaderChangeRequestAcknowledgeImpl implements CliRequests.SubscriptionLeaderChangeRequestAcknowledge, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 1020;

    private SubscriptionLeaderChangeRequestAcknowledgeImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return SubscriptionLeaderChangeRequestAcknowledgeSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SubscriptionLeaderChangeRequestAcknowledgeImpl.class, this);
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
        return true;
    }

    @Override
    public int hashCode() {
        return SubscriptionLeaderChangeRequestAcknowledgeImpl.class.hashCode();
    }

    @Override
    public SubscriptionLeaderChangeRequestAcknowledgeImpl clone() {
        try {
            return (SubscriptionLeaderChangeRequestAcknowledgeImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SubscriptionLeaderChangeRequestAcknowledgeBuilder builder() {
        return new Builder();
    }

    private static class Builder implements SubscriptionLeaderChangeRequestAcknowledgeBuilder {
        @Override
        public CliRequests.SubscriptionLeaderChangeRequestAcknowledge build() {
            return new SubscriptionLeaderChangeRequestAcknowledgeImpl();
        }
    }
}
