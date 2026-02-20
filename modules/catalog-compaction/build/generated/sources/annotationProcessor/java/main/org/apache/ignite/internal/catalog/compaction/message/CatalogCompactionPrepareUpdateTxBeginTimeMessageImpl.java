package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl implements CatalogCompactionPrepareUpdateTxBeginTimeMessage, Cloneable {
    public static final short GROUP_TYPE = 14;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final long timestamp;

    private CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public long timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl.class, this);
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
        var otherMessage = (CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl)other;
        return this.timestamp == otherMessage.timestamp;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.timestamp);
        return result;
    }

    @Override
    public CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl clone() {
        try {
            return (CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder {
        private long timestamp;

        @Override
        public CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder timestamp(long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public long timestamp() {
            return timestamp;
        }

        @Override
        public CatalogCompactionPrepareUpdateTxBeginTimeMessage build() {
            return new CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl(timestamp);
        }
    }
}
