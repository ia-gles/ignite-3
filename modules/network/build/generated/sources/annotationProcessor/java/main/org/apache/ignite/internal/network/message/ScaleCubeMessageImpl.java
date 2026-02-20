package org.apache.ignite.internal.network.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import java.util.Objects;
import org.apache.ignite.internal.network.NetworkMessage;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ScaleCubeMessageImpl implements ScaleCubeMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private Object data;

    private byte[] dataByteArray;

    @IgniteToStringInclude
    private final Map<String, String> headers;

    @IgniteToStringInclude
    private final NetworkMessage message;

    private ScaleCubeMessageImpl(Object data, byte[] dataByteArray, Map<String, String> headers,
            NetworkMessage message) {
        this.data = data;
        this.dataByteArray = dataByteArray;
        this.headers = headers;
        this.message = message;
    }

    byte[] dataByteArray() {
        return dataByteArray;
    }

    @Override
    public Object data() {
        return data;
    }

    @Override
    public Map<String, String> headers() {
        return headers;
    }

    @Override
    public NetworkMessage message() {
        return message;
    }

    @Override
    public MessageSerializer serializer() {
        return ScaleCubeMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ScaleCubeMessageImpl.class, this);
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
        var otherMessage = (ScaleCubeMessageImpl)other;
        return Objects.equals(this.data, otherMessage.data) && Objects.equals(this.headers, otherMessage.headers) && Objects.equals(this.message, otherMessage.message);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.data, this.headers, this.message);
        return result;
    }

    @Override
    public ScaleCubeMessageImpl clone() {
        try {
            return (ScaleCubeMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ScaleCubeMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject dataByteArraymo = marshaller.marshal(data);
        usedDescriptors.addAll(dataByteArraymo.usedDescriptorIds());
        dataByteArray = dataByteArraymo.bytes();

        if (message != null) message.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        data = marshaller.unmarshal(dataByteArray, descriptorsObj);
        dataByteArray = null;
        if (message != null) message.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements ScaleCubeMessageBuilder {
        private Object data;

        private byte[] dataByteArray;

        private Map<String, String> headers;

        private NetworkMessage message;

        @Override
        public ScaleCubeMessageBuilder data(Object data) {
            this.data = data;
            return this;
        }

        @Override
        public ScaleCubeMessageBuilder dataByteArray(byte[] dataByteArray) {
            this.dataByteArray = dataByteArray;
            return this;
        }

        @Override
        public ScaleCubeMessageBuilder headers(Map<String, String> headers) {
            Objects.requireNonNull(headers, "headers is not marked @Nullable");
            this.headers = headers;
            return this;
        }

        @Override
        public ScaleCubeMessageBuilder message(NetworkMessage message) {
            this.message = message;
            return this;
        }

        @Override
        public Object data() {
            return data;
        }

        @Override
        public byte[] dataByteArray() {
            return dataByteArray;
        }

        @Override
        public Map<String, String> headers() {
            return headers;
        }

        @Override
        public NetworkMessage message() {
            return message;
        }

        @Override
        public ScaleCubeMessage build() {
            return new ScaleCubeMessageImpl(data, dataByteArray, Objects.requireNonNull(headers, "headers is not marked @Nullable"), message);
        }
    }
}
