package org.apache.ignite.internal.partition.replicator.network.raft;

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

public class SnapshotMvDataResponseImpl implements SnapshotMvDataResponse, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 14;

    @IgniteToStringInclude
    private final boolean finish;

    @IgniteToStringInclude
    private final List<SnapshotMvDataResponse.ResponseEntry> rows;

    private SnapshotMvDataResponseImpl(boolean finish,
            List<SnapshotMvDataResponse.ResponseEntry> rows) {
        this.finish = finish;
        this.rows = rows;
    }

    @Override
    public boolean finish() {
        return finish;
    }

    @Override
    public List<SnapshotMvDataResponse.ResponseEntry> rows() {
        return rows;
    }

    @Override
    public MessageSerializer serializer() {
        return SnapshotMvDataResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SnapshotMvDataResponseImpl.class, this);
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
        var otherMessage = (SnapshotMvDataResponseImpl)other;
        return Objects.equals(this.rows, otherMessage.rows) && this.finish == otherMessage.finish;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.finish, this.rows);
        return result;
    }

    @Override
    public SnapshotMvDataResponseImpl clone() {
        try {
            return (SnapshotMvDataResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SnapshotMvDataResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (rows != null) {
            for (SnapshotMvDataResponse.ResponseEntry obj : rows) {
                if (obj != null) obj.prepareMarshal(usedDescriptors, marshaller);
            }
        }

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (rows != null) {
            for (SnapshotMvDataResponse.ResponseEntry obj : rows) {
                if (obj != null) obj.unmarshal(marshaller, descriptorsObj);
            }
        }

    }

    private static class Builder implements SnapshotMvDataResponseBuilder {
        private boolean finish;

        private List<SnapshotMvDataResponse.ResponseEntry> rows;

        @Override
        public SnapshotMvDataResponseBuilder finish(boolean finish) {
            this.finish = finish;
            return this;
        }

        @Override
        public SnapshotMvDataResponseBuilder rows(List<SnapshotMvDataResponse.ResponseEntry> rows) {
            Objects.requireNonNull(rows, "rows is not marked @Nullable");
            this.rows = rows;
            return this;
        }

        @Override
        public boolean finish() {
            return finish;
        }

        @Override
        public List<SnapshotMvDataResponse.ResponseEntry> rows() {
            return rows;
        }

        @Override
        public SnapshotMvDataResponse build() {
            return new SnapshotMvDataResponseImpl(finish, Objects.requireNonNull(rows, "rows is not marked @Nullable"));
        }
    }
}
