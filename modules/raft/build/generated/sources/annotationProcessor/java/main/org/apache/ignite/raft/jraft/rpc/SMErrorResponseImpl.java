package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;
import org.apache.ignite.raft.jraft.rpc.impl.SMThrowable;

public class SMErrorResponseImpl implements RpcRequests.SMErrorResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3014;

    @IgniteToStringInclude
    private SMThrowable error;

    private byte[] errorByteArray;

    private SMErrorResponseImpl(SMThrowable error, byte[] errorByteArray) {
        if (error == null && errorByteArray == null) {
            throw new NullPointerException("error is not marked @Nullable");
        }
        this.error = error;
        this.errorByteArray = errorByteArray;
    }

    byte[] errorByteArray() {
        return errorByteArray;
    }

    @Override
    public SMThrowable error() {
        return error;
    }

    @Override
    public MessageSerializer serializer() {
        return SMErrorResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(SMErrorResponseImpl.class, this);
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
        var otherMessage = (SMErrorResponseImpl)other;
        return Objects.equals(this.error, otherMessage.error);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.error);
        return result;
    }

    @Override
    public SMErrorResponseImpl clone() {
        try {
            return (SMErrorResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static SMErrorResponseBuilder builder() {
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

    private static class Builder implements SMErrorResponseBuilder {
        private SMThrowable error;

        private byte[] errorByteArray;

        @Override
        public SMErrorResponseBuilder error(SMThrowable error) {
            Objects.requireNonNull(error, "error is not marked @Nullable");
            this.error = error;
            return this;
        }

        @Override
        public SMErrorResponseBuilder errorByteArray(byte[] errorByteArray) {
            this.errorByteArray = errorByteArray;
            return this;
        }

        @Override
        public SMThrowable error() {
            return error;
        }

        @Override
        public byte[] errorByteArray() {
            return errorByteArray;
        }

        @Override
        public RpcRequests.SMErrorResponse build() {
            return new SMErrorResponseImpl(error, errorByteArray);
        }
    }
}
