package org.apache.ignite.internal.catalog.compaction.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CatalogCompactionMinimumTimesResponseImpl implements CatalogCompactionMinimumTimesResponse, Cloneable {
    public static final short GROUP_TYPE = 14;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final long activeTxMinimumRequiredTime;

    @IgniteToStringInclude
    private final long minimumRequiredTime;

    @IgniteToStringInclude
    private final List<AvailablePartitionsMessage> partitions;

    private CatalogCompactionMinimumTimesResponseImpl(long activeTxMinimumRequiredTime,
            long minimumRequiredTime, List<AvailablePartitionsMessage> partitions) {
        this.activeTxMinimumRequiredTime = activeTxMinimumRequiredTime;
        this.minimumRequiredTime = minimumRequiredTime;
        this.partitions = partitions;
    }

    @Override
    public long activeTxMinimumRequiredTime() {
        return activeTxMinimumRequiredTime;
    }

    @Override
    public long minimumRequiredTime() {
        return minimumRequiredTime;
    }

    @Override
    public List<AvailablePartitionsMessage> partitions() {
        return partitions;
    }

    @Override
    public MessageSerializer serializer() {
        return CatalogCompactionMinimumTimesResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CatalogCompactionMinimumTimesResponseImpl.class, this);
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
        var otherMessage = (CatalogCompactionMinimumTimesResponseImpl)other;
        return Objects.equals(this.partitions, otherMessage.partitions) && this.activeTxMinimumRequiredTime == otherMessage.activeTxMinimumRequiredTime && this.minimumRequiredTime == otherMessage.minimumRequiredTime;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.activeTxMinimumRequiredTime, this.minimumRequiredTime, this.partitions);
        return result;
    }

    @Override
    public CatalogCompactionMinimumTimesResponseImpl clone() {
        try {
            return (CatalogCompactionMinimumTimesResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CatalogCompactionMinimumTimesResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitions != null) {
            for (AvailablePartitionsMessage obj : partitions) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (partitions != null) {
            for (AvailablePartitionsMessage obj : partitions) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements CatalogCompactionMinimumTimesResponseBuilder {
        private long activeTxMinimumRequiredTime;

        private long minimumRequiredTime;

        private List<AvailablePartitionsMessage> partitions;

        @Override
        public CatalogCompactionMinimumTimesResponseBuilder activeTxMinimumRequiredTime(
                long activeTxMinimumRequiredTime) {
            this.activeTxMinimumRequiredTime = activeTxMinimumRequiredTime;
            return this;
        }

        @Override
        public CatalogCompactionMinimumTimesResponseBuilder minimumRequiredTime(
                long minimumRequiredTime) {
            this.minimumRequiredTime = minimumRequiredTime;
            return this;
        }

        @Override
        public CatalogCompactionMinimumTimesResponseBuilder partitions(
                List<AvailablePartitionsMessage> partitions) {
            Objects.requireNonNull(partitions, "partitions is not marked @Nullable");
            this.partitions = partitions;
            return this;
        }

        @Override
        public long activeTxMinimumRequiredTime() {
            return activeTxMinimumRequiredTime;
        }

        @Override
        public long minimumRequiredTime() {
            return minimumRequiredTime;
        }

        @Override
        public List<AvailablePartitionsMessage> partitions() {
            return partitions;
        }

        @Override
        public CatalogCompactionMinimumTimesResponse build() {
            return new CatalogCompactionMinimumTimesResponseImpl(activeTxMinimumRequiredTime, minimumRequiredTime, Objects.requireNonNull(partitions, "partitions is not marked @Nullable"));
        }
    }
}
