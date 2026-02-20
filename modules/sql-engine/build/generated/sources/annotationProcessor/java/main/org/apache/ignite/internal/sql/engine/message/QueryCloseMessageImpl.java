package org.apache.ignite.internal.sql.engine.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class QueryCloseMessageImpl implements QueryCloseMessage, Cloneable {
    public static final short GROUP_TYPE = 4;

    public static final short TYPE = 5;

    @IgniteToStringInclude
    private final int executionToken;

    @IgniteToStringInclude
    private final UUID queryId;

    private QueryCloseMessageImpl(int executionToken, UUID queryId) {
        this.executionToken = executionToken;
        this.queryId = queryId;
    }

    @Override
    public int executionToken() {
        return executionToken;
    }

    @Override
    public UUID queryId() {
        return queryId;
    }

    @Override
    public MessageSerializer serializer() {
        return QueryCloseMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(QueryCloseMessageImpl.class, this);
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
        var otherMessage = (QueryCloseMessageImpl)other;
        return Objects.equals(this.queryId, otherMessage.queryId) && this.executionToken == otherMessage.executionToken;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.executionToken, this.queryId);
        return result;
    }

    @Override
    public QueryCloseMessageImpl clone() {
        try {
            return (QueryCloseMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static QueryCloseMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements QueryCloseMessageBuilder {
        private int executionToken;

        private UUID queryId;

        @Override
        public QueryCloseMessageBuilder executionToken(int executionToken) {
            this.executionToken = executionToken;
            return this;
        }

        @Override
        public QueryCloseMessageBuilder queryId(UUID queryId) {
            Objects.requireNonNull(queryId, "queryId is not marked @Nullable");
            this.queryId = queryId;
            return this;
        }

        @Override
        public int executionToken() {
            return executionToken;
        }

        @Override
        public UUID queryId() {
            return queryId;
        }

        @Override
        public QueryCloseMessage build() {
            return new QueryCloseMessageImpl(executionToken, Objects.requireNonNull(queryId, "queryId is not marked @Nullable"));
        }
    }
}
