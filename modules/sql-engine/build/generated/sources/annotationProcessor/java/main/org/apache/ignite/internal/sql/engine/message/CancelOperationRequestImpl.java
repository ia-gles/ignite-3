package org.apache.ignite.internal.sql.engine.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CancelOperationRequestImpl implements CancelOperationRequest, Cloneable {
    public static final short GROUP_TYPE = 4;

    public static final short TYPE = 6;

    @IgniteToStringInclude
    private final String operationId;

    @IgniteToStringInclude
    private final int typeId;

    private CancelOperationRequestImpl(String operationId, int typeId) {
        this.operationId = operationId;
        this.typeId = typeId;
    }

    @Override
    public String operationId() {
        return operationId;
    }

    @Override
    public int typeId() {
        return typeId;
    }

    @Override
    public MessageSerializer serializer() {
        return CancelOperationRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CancelOperationRequestImpl.class, this);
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
        var otherMessage = (CancelOperationRequestImpl)other;
        return Objects.equals(this.operationId, otherMessage.operationId) && this.typeId == otherMessage.typeId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.typeId, this.operationId);
        return result;
    }

    @Override
    public CancelOperationRequestImpl clone() {
        try {
            return (CancelOperationRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CancelOperationRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements CancelOperationRequestBuilder {
        private String operationId;

        private int typeId;

        @Override
        public CancelOperationRequestBuilder operationId(String operationId) {
            Objects.requireNonNull(operationId, "operationId is not marked @Nullable");
            this.operationId = operationId;
            return this;
        }

        @Override
        public CancelOperationRequestBuilder typeId(int typeId) {
            this.typeId = typeId;
            return this;
        }

        @Override
        public String operationId() {
            return operationId;
        }

        @Override
        public int typeId() {
            return typeId;
        }

        @Override
        public CancelOperationRequest build() {
            return new CancelOperationRequestImpl(Objects.requireNonNull(operationId, "operationId is not marked @Nullable"), typeId);
        }
    }
}
