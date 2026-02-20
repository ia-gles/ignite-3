package org.apache.ignite.internal.deployunit.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class DownloadUnitRequestImpl implements DownloadUnitRequest, Cloneable {
    public static final short GROUP_TYPE = 10;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final String id;

    @IgniteToStringInclude
    private final String version;

    private DownloadUnitRequestImpl(String id, String version) {
        this.id = id;
        this.version = version;
    }

    @Override
    public String id() {
        return id;
    }

    @Override
    public String version() {
        return version;
    }

    @Override
    public MessageSerializer serializer() {
        return DownloadUnitRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(DownloadUnitRequestImpl.class, this);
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
        var otherMessage = (DownloadUnitRequestImpl)other;
        return Objects.equals(this.id, otherMessage.id) && Objects.equals(this.version, otherMessage.version);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.id, this.version);
        return result;
    }

    @Override
    public DownloadUnitRequestImpl clone() {
        try {
            return (DownloadUnitRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static DownloadUnitRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements DownloadUnitRequestBuilder {
        private String id;

        private String version;

        @Override
        public DownloadUnitRequestBuilder id(String id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public DownloadUnitRequestBuilder version(String version) {
            Objects.requireNonNull(version, "version is not marked @Nullable");
            this.version = version;
            return this;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public String version() {
            return version;
        }

        @Override
        public DownloadUnitRequest build() {
            return new DownloadUnitRequestImpl(Objects.requireNonNull(id, "id is not marked @Nullable"), Objects.requireNonNull(version, "version is not marked @Nullable"));
        }
    }
}
