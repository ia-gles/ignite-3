package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.S;

public class CatalogCompactionMinimumTimesRequestImpl implements CatalogCompactionMinimumTimesRequest, Cloneable {
    public static final short GROUP_TYPE = 14;

    public static final short TYPE = 0;

    private CatalogCompactionMinimumTimesRequestImpl() {
    }

    @Override
    public MessageSerializer serializer() {
        return CatalogCompactionMinimumTimesRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CatalogCompactionMinimumTimesRequestImpl.class, this);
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
        return CatalogCompactionMinimumTimesRequestImpl.class.hashCode();
    }

    @Override
    public CatalogCompactionMinimumTimesRequestImpl clone() {
        try {
            return (CatalogCompactionMinimumTimesRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CatalogCompactionMinimumTimesRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CatalogCompactionMinimumTimesRequestBuilder {
        @Override
        public CatalogCompactionMinimumTimesRequest build() {
            return new CatalogCompactionMinimumTimesRequestImpl();
        }
    }
}
