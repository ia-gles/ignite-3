package org.apache.ignite.internal.compute.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class DeploymentUnitMsgImpl implements DeploymentUnitMsg, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 2;

    @IgniteToStringInclude
    private final String name;

    @IgniteToStringInclude
    private final String version;

    private DeploymentUnitMsgImpl(String name, String version) {
        this.name = name;
        this.version = version;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public String version() {
        return version;
    }

    @Override
    public MessageSerializer serializer() {
        return DeploymentUnitMsgSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(DeploymentUnitMsgImpl.class, this);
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
        var otherMessage = (DeploymentUnitMsgImpl)other;
        return Objects.equals(this.name, otherMessage.name) && Objects.equals(this.version, otherMessage.version);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.name, this.version);
        return result;
    }

    @Override
    public DeploymentUnitMsgImpl clone() {
        try {
            return (DeploymentUnitMsgImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static DeploymentUnitMsgBuilder builder() {
        return new Builder();
    }

    private static class Builder implements DeploymentUnitMsgBuilder {
        private String name;

        private String version;

        @Override
        public DeploymentUnitMsgBuilder name(String name) {
            Objects.requireNonNull(name, "name is not marked @Nullable");
            this.name = name;
            return this;
        }

        @Override
        public DeploymentUnitMsgBuilder version(String version) {
            Objects.requireNonNull(version, "version is not marked @Nullable");
            this.version = version;
            return this;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public String version() {
            return version;
        }

        @Override
        public DeploymentUnitMsg build() {
            return new DeploymentUnitMsgImpl(Objects.requireNonNull(name, "name is not marked @Nullable"), Objects.requireNonNull(version, "version is not marked @Nullable"));
        }
    }
}
