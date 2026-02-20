package org.apache.ignite.internal.network.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.NetworkMessage;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class InvokeResponseImpl implements InvokeResponse, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final long correlationId;

    @IgniteToStringInclude
    private final NetworkMessage message;

    private InvokeResponseImpl(long correlationId, NetworkMessage message) {
        this.correlationId = correlationId;
        this.message = message;
    }

    @Override
    public long correlationId() {
        return correlationId;
    }

    @Override
    public NetworkMessage message() {
        return message;
    }

    @Override
    public MessageSerializer serializer() {
        return InvokeResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(InvokeResponseImpl.class, this);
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
        var otherMessage = (InvokeResponseImpl)other;
        return Objects.equals(this.message, otherMessage.message) && this.correlationId == otherMessage.correlationId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.correlationId, this.message);
        return result;
    }

    @Override
    public InvokeResponseImpl clone() {
        try {
            return (InvokeResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static InvokeResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (message != null) message.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (message != null) message.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements InvokeResponseBuilder {
        private long correlationId;

        private NetworkMessage message;

        @Override
        public InvokeResponseBuilder correlationId(long correlationId) {
            this.correlationId = correlationId;
            return this;
        }

        @Override
        public InvokeResponseBuilder message(NetworkMessage message) {
            Objects.requireNonNull(message, "message is not marked @Nullable");
            this.message = message;
            return this;
        }

        @Override
        public long correlationId() {
            return correlationId;
        }

        @Override
        public NetworkMessage message() {
            return message;
        }

        @Override
        public InvokeResponse build() {
            return new InvokeResponseImpl(correlationId, Objects.requireNonNull(message, "message is not marked @Nullable"));
        }
    }
}
