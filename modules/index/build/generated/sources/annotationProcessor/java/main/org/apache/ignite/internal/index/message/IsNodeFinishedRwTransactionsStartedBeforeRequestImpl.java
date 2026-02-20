package org.apache.ignite.internal.index.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class IsNodeFinishedRwTransactionsStartedBeforeRequestImpl implements IsNodeFinishedRwTransactionsStartedBeforeRequest, Cloneable {
    public static final short GROUP_TYPE = 12;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final int targetCatalogVersion;

    private IsNodeFinishedRwTransactionsStartedBeforeRequestImpl(int targetCatalogVersion) {
        this.targetCatalogVersion = targetCatalogVersion;
    }

    @Override
    public int targetCatalogVersion() {
        return targetCatalogVersion;
    }

    @Override
    public MessageSerializer serializer() {
        return IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(IsNodeFinishedRwTransactionsStartedBeforeRequestImpl.class, this);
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
        var otherMessage = (IsNodeFinishedRwTransactionsStartedBeforeRequestImpl)other;
        return this.targetCatalogVersion == otherMessage.targetCatalogVersion;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.targetCatalogVersion);
        return result;
    }

    @Override
    public IsNodeFinishedRwTransactionsStartedBeforeRequestImpl clone() {
        try {
            return (IsNodeFinishedRwTransactionsStartedBeforeRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder {
        private int targetCatalogVersion;

        @Override
        public IsNodeFinishedRwTransactionsStartedBeforeRequestBuilder targetCatalogVersion(
                int targetCatalogVersion) {
            this.targetCatalogVersion = targetCatalogVersion;
            return this;
        }

        @Override
        public int targetCatalogVersion() {
            return targetCatalogVersion;
        }

        @Override
        public IsNodeFinishedRwTransactionsStartedBeforeRequest build() {
            return new IsNodeFinishedRwTransactionsStartedBeforeRequestImpl(targetCatalogVersion);
        }
    }
}
