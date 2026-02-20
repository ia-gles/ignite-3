package org.apache.ignite.internal.partition.replicator.network.command;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class TimedBinaryRowMessageImpl implements TimedBinaryRowMessage, Cloneable {
    public static final short GROUP_TYPE = 9;

    public static final short TYPE = 24;

    @IgniteToStringInclude
    private final BinaryRowMessage binaryRowMessage;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private TimedBinaryRowMessageImpl(BinaryRowMessage binaryRowMessage,
            HybridTimestamp timestamp) {
        this.binaryRowMessage = binaryRowMessage;
        this.timestamp = timestamp;
    }

    @Override
    public BinaryRowMessage binaryRowMessage() {
        return binaryRowMessage;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return TimedBinaryRowMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(TimedBinaryRowMessageImpl.class, this);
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
        var otherMessage = (TimedBinaryRowMessageImpl)other;
        return Objects.equals(this.binaryRowMessage, otherMessage.binaryRowMessage) && Objects.equals(this.timestamp, otherMessage.timestamp);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.binaryRowMessage, this.timestamp);
        return result;
    }

    @Override
    public TimedBinaryRowMessageImpl clone() {
        try {
            return (TimedBinaryRowMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static TimedBinaryRowMessageBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (binaryRowMessage != null) binaryRowMessage.prepareMarshal(usedDescriptors, marshaller);
    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        if (binaryRowMessage != null) binaryRowMessage.unmarshal(marshaller, descriptorsObj);
    }

    private static class Builder implements TimedBinaryRowMessageBuilder {
        private BinaryRowMessage binaryRowMessage;

        private HybridTimestamp timestamp;

        @Override
        public TimedBinaryRowMessageBuilder binaryRowMessage(BinaryRowMessage binaryRowMessage) {
            this.binaryRowMessage = binaryRowMessage;
            return this;
        }

        @Override
        public TimedBinaryRowMessageBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public BinaryRowMessage binaryRowMessage() {
            return binaryRowMessage;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TimedBinaryRowMessage build() {
            return new TimedBinaryRowMessageImpl(binaryRowMessage, timestamp);
        }
    }
}
