package org.apache.ignite.internal.sql.engine.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class QueryStartResponseImpl implements QueryStartResponse, Cloneable {
    public static final short GROUP_TYPE = 4;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private Throwable error;

    private byte[] errorByteArray;

    @IgniteToStringInclude
    private final int executionToken;

    @IgniteToStringInclude
    private final long fragmentId;

    @IgniteToStringInclude
    private final UUID queryId;

    private QueryStartResponseImpl(Throwable error, byte[] errorByteArray, int executionToken,
            long fragmentId, UUID queryId) {
        this.error = error;
        this.errorByteArray = errorByteArray;
        this.executionToken = executionToken;
        this.fragmentId = fragmentId;
        this.queryId = queryId;
    }

    byte[] errorByteArray() {
        return errorByteArray;
    }

    @Override
    public Throwable error() {
        return error;
    }

    @Override
    public int executionToken() {
        return executionToken;
    }

    @Override
    public long fragmentId() {
        return fragmentId;
    }

    @Override
    public UUID queryId() {
        return queryId;
    }

    @Override
    public MessageSerializer serializer() {
        return QueryStartResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(QueryStartResponseImpl.class, this);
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
        var otherMessage = (QueryStartResponseImpl)other;
        return Objects.equals(this.error, otherMessage.error) && Objects.equals(this.queryId, otherMessage.queryId) && this.executionToken == otherMessage.executionToken && this.fragmentId == otherMessage.fragmentId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.executionToken, this.fragmentId, this.error, this.queryId);
        return result;
    }

    @Override
    public QueryStartResponseImpl clone() {
        try {
            return (QueryStartResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static QueryStartResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject errorByteArraymo = marshaller.marshal(error);
        usedDescriptors.addAll(errorByteArraymo.usedDescriptorIds());
        errorByteArray = errorByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        error = marshaller.unmarshal(errorByteArray, descriptorsObj);
        errorByteArray = null;
    }

    private static class Builder implements QueryStartResponseBuilder {
        private Throwable error;

        private byte[] errorByteArray;

        private int executionToken;

        private long fragmentId;

        private UUID queryId;

        @Override
        public QueryStartResponseBuilder error(Throwable error) {
            this.error = error;
            return this;
        }

        @Override
        public QueryStartResponseBuilder errorByteArray(byte[] errorByteArray) {
            this.errorByteArray = errorByteArray;
            return this;
        }

        @Override
        public QueryStartResponseBuilder executionToken(int executionToken) {
            this.executionToken = executionToken;
            return this;
        }

        @Override
        public QueryStartResponseBuilder fragmentId(long fragmentId) {
            this.fragmentId = fragmentId;
            return this;
        }

        @Override
        public QueryStartResponseBuilder queryId(UUID queryId) {
            Objects.requireNonNull(queryId, "queryId is not marked @Nullable");
            this.queryId = queryId;
            return this;
        }

        @Override
        public Throwable error() {
            return error;
        }

        @Override
        public byte[] errorByteArray() {
            return errorByteArray;
        }

        @Override
        public int executionToken() {
            return executionToken;
        }

        @Override
        public long fragmentId() {
            return fragmentId;
        }

        @Override
        public UUID queryId() {
            return queryId;
        }

        @Override
        public QueryStartResponse build() {
            return new QueryStartResponseImpl(error, errorByteArray, executionToken, fragmentId, Objects.requireNonNull(queryId, "queryId is not marked @Nullable"));
        }
    }
}
