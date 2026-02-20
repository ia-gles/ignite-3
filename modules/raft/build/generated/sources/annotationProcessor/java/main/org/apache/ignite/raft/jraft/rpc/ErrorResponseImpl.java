package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ErrorResponseImpl implements RpcRequests.ErrorResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3001;

    @IgniteToStringInclude
    private final int errorCode;

    @IgniteToStringInclude
    private final String errorMsg;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final Long maxObservableSafeTimeViolatedValue;

    private ErrorResponseImpl(int errorCode, String errorMsg, String leaderId,
            Long maxObservableSafeTimeViolatedValue) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.leaderId = leaderId;
        this.maxObservableSafeTimeViolatedValue = maxObservableSafeTimeViolatedValue;
    }

    @Override
    public int errorCode() {
        return errorCode;
    }

    @Override
    public String errorMsg() {
        return errorMsg;
    }

    @Override
    public String leaderId() {
        return leaderId;
    }

    @Override
    public Long maxObservableSafeTimeViolatedValue() {
        return maxObservableSafeTimeViolatedValue;
    }

    @Override
    public MessageSerializer serializer() {
        return ErrorResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ErrorResponseImpl.class, this);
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
        var otherMessage = (ErrorResponseImpl)other;
        return Objects.equals(this.errorMsg, otherMessage.errorMsg) && Objects.equals(this.leaderId, otherMessage.leaderId) && Objects.equals(this.maxObservableSafeTimeViolatedValue, otherMessage.maxObservableSafeTimeViolatedValue) && this.errorCode == otherMessage.errorCode;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.errorCode, this.errorMsg, this.leaderId, this.maxObservableSafeTimeViolatedValue);
        return result;
    }

    @Override
    public ErrorResponseImpl clone() {
        try {
            return (ErrorResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ErrorResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ErrorResponseBuilder {
        private int errorCode;

        private String errorMsg;

        private String leaderId;

        private Long maxObservableSafeTimeViolatedValue;

        @Override
        public ErrorResponseBuilder errorCode(int errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        @Override
        public ErrorResponseBuilder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        @Override
        public ErrorResponseBuilder leaderId(String leaderId) {
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public ErrorResponseBuilder maxObservableSafeTimeViolatedValue(
                Long maxObservableSafeTimeViolatedValue) {
            this.maxObservableSafeTimeViolatedValue = maxObservableSafeTimeViolatedValue;
            return this;
        }

        @Override
        public int errorCode() {
            return errorCode;
        }

        @Override
        public String errorMsg() {
            return errorMsg;
        }

        @Override
        public String leaderId() {
            return leaderId;
        }

        @Override
        public Long maxObservableSafeTimeViolatedValue() {
            return maxObservableSafeTimeViolatedValue;
        }

        @Override
        public RpcRequests.ErrorResponse build() {
            return new ErrorResponseImpl(errorCode, errorMsg, leaderId, maxObservableSafeTimeViolatedValue);
        }
    }
}
