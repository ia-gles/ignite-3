package org.apache.ignite.internal.metastorage.command;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class GetChecksumCommandImpl implements GetChecksumCommand, Cloneable {
    public static final short GROUP_TYPE = 111;

    public static final short TYPE = 34;

    @IgniteToStringInclude
    private final long revision;

    private GetChecksumCommandImpl(long revision) {
        this.revision = revision;
    }

    @Override
    public long revision() {
        return revision;
    }

    @Override
    public MessageSerializer serializer() {
        return GetChecksumCommandSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(GetChecksumCommandImpl.class, this);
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
        var otherMessage = (GetChecksumCommandImpl)other;
        return this.revision == otherMessage.revision;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.revision);
        return result;
    }

    @Override
    public GetChecksumCommandImpl clone() {
        try {
            return (GetChecksumCommandImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static GetChecksumCommandBuilder builder() {
        return new Builder();
    }

    private static class Builder implements GetChecksumCommandBuilder {
        private long revision;

        @Override
        public GetChecksumCommandBuilder revision(long revision) {
            this.revision = revision;
            return this;
        }

        @Override
        public long revision() {
            return revision;
        }

        @Override
        public GetChecksumCommand build() {
            return new GetChecksumCommandImpl(revision);
        }
    }
}
