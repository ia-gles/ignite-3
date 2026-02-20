package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CmgPrepareInitMessageImpl implements CmgPrepareInitMessage, Cloneable {
    public static final short GROUP_TYPE = 7;

    public static final short TYPE = 9;

    @IgniteToStringInclude
    private final boolean initInitiatorColocationEnabled;

    private CmgPrepareInitMessageImpl(boolean initInitiatorColocationEnabled) {
        this.initInitiatorColocationEnabled = initInitiatorColocationEnabled;
    }

    @Override
    public boolean initInitiatorColocationEnabled() {
        return initInitiatorColocationEnabled;
    }

    @Override
    public MessageSerializer serializer() {
        return CmgPrepareInitMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CmgPrepareInitMessageImpl.class, this);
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
        var otherMessage = (CmgPrepareInitMessageImpl)other;
        return this.initInitiatorColocationEnabled == otherMessage.initInitiatorColocationEnabled;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.initInitiatorColocationEnabled);
        return result;
    }

    @Override
    public CmgPrepareInitMessageImpl clone() {
        try {
            return (CmgPrepareInitMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CmgPrepareInitMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CmgPrepareInitMessageBuilder {
        private boolean initInitiatorColocationEnabled;

        @Override
        public CmgPrepareInitMessageBuilder initInitiatorColocationEnabled(
                boolean initInitiatorColocationEnabled) {
            this.initInitiatorColocationEnabled = initInitiatorColocationEnabled;
            return this;
        }

        @Override
        public boolean initInitiatorColocationEnabled() {
            return initInitiatorColocationEnabled;
        }

        @Override
        public CmgPrepareInitMessage build() {
            return new CmgPrepareInitMessageImpl(initInitiatorColocationEnabled);
        }
    }
}
