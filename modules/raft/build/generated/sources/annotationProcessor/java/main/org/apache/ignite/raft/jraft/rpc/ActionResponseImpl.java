package org.apache.ignite.raft.jraft.rpc;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ActionResponseImpl implements ActionResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 4002;

    @IgniteToStringInclude
    private Object result;

    private byte[] resultByteArray;

    private ActionResponseImpl(Object result, byte[] resultByteArray) {
        this.result = result;
        this.resultByteArray = resultByteArray;
    }

    byte[] resultByteArray() {
        return resultByteArray;
    }

    @Override
    public Object result() {
        return result;
    }

    @Override
    public MessageSerializer serializer() {
        return ActionResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ActionResponseImpl.class, this);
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
        var otherMessage = (ActionResponseImpl)other;
        return Objects.equals(this.result, otherMessage.result);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.result);
        return result;
    }

    @Override
    public ActionResponseImpl clone() {
        try {
            return (ActionResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ActionResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject resultByteArraymo = marshaller.marshal(result);
        usedDescriptors.addAll(resultByteArraymo.usedDescriptorIds());
        resultByteArray = resultByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        result = marshaller.unmarshal(resultByteArray, descriptorsObj);
        resultByteArray = null;
    }

    private static class Builder implements ActionResponseBuilder {
        private Object result;

        private byte[] resultByteArray;

        @Override
        public ActionResponseBuilder result(Object result) {
            this.result = result;
            return this;
        }

        @Override
        public ActionResponseBuilder resultByteArray(byte[] resultByteArray) {
            this.resultByteArray = resultByteArray;
            return this;
        }

        @Override
        public Object result() {
            return result;
        }

        @Override
        public byte[] resultByteArray() {
            return resultByteArray;
        }

        @Override
        public ActionResponse build() {
            return new ActionResponseImpl(result, resultByteArray);
        }
    }
}
