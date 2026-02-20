package org.apache.ignite.internal.tx.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class VacuumTxStatesCommandImpl implements VacuumTxStatesCommand, Cloneable {
    public static final short GROUP_TYPE = 5;

    public static final short TYPE = 13;

    @IgniteToStringInclude
    private final Set<UUID> txIds;

    private VacuumTxStatesCommandImpl(Set<UUID> txIds) {
        this.txIds = txIds;
    }

    @Override
    public Set<UUID> txIds() {
        return txIds;
    }

    @Override
    public MessageSerializer serializer() {
        return VacuumTxStatesCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(VacuumTxStatesCommandImpl.class, this);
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
        var otherMessage = (VacuumTxStatesCommandImpl)other;
        return Objects.equals(this.txIds, otherMessage.txIds);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.txIds);
        return result;
    }

    @Override
    public VacuumTxStatesCommandImpl clone() {
        try {
            return (VacuumTxStatesCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static VacuumTxStatesCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements VacuumTxStatesCommandBuilder {
        private Set<UUID> txIds;

        @Override
        public VacuumTxStatesCommandBuilder txIds(Set<UUID> txIds) {
            Objects.requireNonNull(txIds, "txIds is not marked @Nullable");
            this.txIds = txIds;
            return this;
        }

        @Override
        public Set<UUID> txIds() {
            return txIds;
        }

        @Override
        public VacuumTxStatesCommand build() {
            return new VacuumTxStatesCommandImpl(Objects.requireNonNull(txIds, "txIds is not marked @Nullable"));
        }
    }
}
