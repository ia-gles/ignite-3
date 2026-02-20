package org.apache.ignite.internal.deployunit.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.deployunit.UnitContent;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class DownloadUnitResponseImpl implements DownloadUnitResponse, Cloneable {
    public static final short GROUP_TYPE = 10;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private UnitContent unitContent;

    private byte[] unitContentByteArray;

    private DownloadUnitResponseImpl(UnitContent unitContent, byte[] unitContentByteArray) {
        if (unitContent == null && unitContentByteArray == null) {
            throw new NullPointerException("unitContent is not marked @Nullable");
        }
        this.unitContent = unitContent;
        this.unitContentByteArray = unitContentByteArray;
    }

    byte[] unitContentByteArray() {
        return unitContentByteArray;
    }

    @Override
    public UnitContent unitContent() {
        return unitContent;
    }

    @Override
    public MessageSerializer serializer() {
        return DownloadUnitResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(DownloadUnitResponseImpl.class, this);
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
        var otherMessage = (DownloadUnitResponseImpl)other;
        return Objects.equals(this.unitContent, otherMessage.unitContent);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.unitContent);
        return result;
    }

    @Override
    public DownloadUnitResponseImpl clone() {
        try {
            return (DownloadUnitResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static DownloadUnitResponseBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject unitContentByteArraymo = marshaller.marshal(unitContent);
        usedDescriptors.addAll(unitContentByteArraymo.usedDescriptorIds());
        unitContentByteArray = unitContentByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        unitContent = marshaller.unmarshal(unitContentByteArray, descriptorsObj);
        unitContentByteArray = null;
    }

    private static class Builder implements DownloadUnitResponseBuilder {
        private UnitContent unitContent;

        private byte[] unitContentByteArray;

        @Override
        public DownloadUnitResponseBuilder unitContent(UnitContent unitContent) {
            Objects.requireNonNull(unitContent, "unitContent is not marked @Nullable");
            this.unitContent = unitContent;
            return this;
        }

        @Override
        public DownloadUnitResponseBuilder unitContentByteArray(byte[] unitContentByteArray) {
            this.unitContentByteArray = unitContentByteArray;
            return this;
        }

        @Override
        public UnitContent unitContent() {
            return unitContent;
        }

        @Override
        public byte[] unitContentByteArray() {
            return unitContentByteArray;
        }

        @Override
        public DownloadUnitResponse build() {
            return new DownloadUnitResponseImpl(unitContent, unitContentByteArray);
        }
    }
}
