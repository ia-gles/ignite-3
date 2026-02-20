package org.apache.ignite.internal.deployunit.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class StopDeployRequestImpl implements StopDeployRequest, Cloneable {
    public static final short GROUP_TYPE = 10;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final String id;

    @IgniteToStringInclude
    private final String version;

    private StopDeployRequestImpl(String id, String version) {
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
        return StopDeployRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(StopDeployRequestImpl.class, this);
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
        var otherMessage = (StopDeployRequestImpl)other;
        return Objects.equals(this.id, otherMessage.id) && Objects.equals(this.version, otherMessage.version);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.id, this.version);
        return result;
    }

    @Override
    public StopDeployRequestImpl clone() {
        try {
            return (StopDeployRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static StopDeployRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements StopDeployRequestBuilder {
        private String id;

        private String version;

        @Override
        public StopDeployRequestBuilder id(String id) {
            Objects.requireNonNull(id, "id is not marked @Nullable");
            this.id = id;
            return this;
        }

        @Override
        public StopDeployRequestBuilder version(String version) {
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
        public StopDeployRequest build() {
            return new StopDeployRequestImpl(Objects.requireNonNull(id, "id is not marked @Nullable"), Objects.requireNonNull(version, "version is not marked @Nullable"));
        }
    }
}
