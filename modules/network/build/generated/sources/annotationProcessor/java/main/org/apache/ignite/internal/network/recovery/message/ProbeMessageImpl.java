package org.apache.ignite.internal.network.recovery.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class ProbeMessageImpl implements ProbeMessage, Cloneable {
    public static final short GROUP_TYPE = 1;

    public static final short TYPE = 12;

    @IgniteToStringInclude
    private final byte dummy;

    private ProbeMessageImpl(byte dummy) {
        this.dummy = dummy;
    }

    @Override
    public byte dummy() {
        return dummy;
    }

    @Override
    public MessageSerializer serializer() {
        return ProbeMessageSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(ProbeMessageImpl.class, this);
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
        var otherMessage = (ProbeMessageImpl)other;
        return this.dummy == otherMessage.dummy;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.dummy);
        return result;
    }

    @Override
    public ProbeMessageImpl clone() {
        try {
            return (ProbeMessageImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static ProbeMessageBuilder builder() {
        return new Builder();
    }

    private static class Builder implements ProbeMessageBuilder {
        private byte dummy;

        @Override
        public ProbeMessageBuilder dummy(byte dummy) {
            this.dummy = dummy;
            return this;
        }

        @Override
        public byte dummy() {
            return dummy;
        }

        @Override
        public ProbeMessage build() {
            return new ProbeMessageImpl(dummy);
        }
    }
}
