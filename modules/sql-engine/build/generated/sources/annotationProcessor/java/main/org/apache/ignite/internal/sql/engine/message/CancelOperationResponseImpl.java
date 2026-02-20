package org.apache.ignite.internal.sql.engine.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Boolean;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.Throwable;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class CancelOperationResponseImpl implements CancelOperationResponse, Cloneable {
    public static final short GROUP_TYPE = 4;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private Throwable error;

    private byte[] errorByteArray;

    @IgniteToStringInclude
    private final Boolean result;

    private CancelOperationResponseImpl(Throwable error, byte[] errorByteArray, Boolean result) {
        this.error = error;
        this.errorByteArray = errorByteArray;
        this.result = result;
    }

    byte[] errorByteArray() {
        return errorByteArray;
    }

    @Override
    public Throwable error() {
        return error;
    }

    @Override
    public Boolean result() {
        return result;
    }

    @Override
    public MessageSerializer serializer() {
        return CancelOperationResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(CancelOperationResponseImpl.class, this);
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
        var otherMessage = (CancelOperationResponseImpl)other;
        return Objects.equals(this.error, otherMessage.error) && Objects.equals(this.result, otherMessage.result);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.error, this.result);
        return result;
    }

    @Override
    public CancelOperationResponseImpl clone() {
        try {
            return (CancelOperationResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static CancelOperationResponseBuilder builder() {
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

    private static class Builder implements CancelOperationResponseBuilder {
        private Throwable error;

        private byte[] errorByteArray;

        private Boolean result;

        @Override
        public CancelOperationResponseBuilder error(Throwable error) {
            this.error = error;
            return this;
        }

        @Override
        public CancelOperationResponseBuilder errorByteArray(byte[] errorByteArray) {
            this.errorByteArray = errorByteArray;
            return this;
        }

        @Override
        public CancelOperationResponseBuilder result(Boolean result) {
            this.result = result;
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
        public Boolean result() {
            return result;
        }

        @Override
        public CancelOperationResponse build() {
            return new CancelOperationResponseImpl(error, errorByteArray, result);
        }
    }
}
