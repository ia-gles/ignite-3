package org.apache.ignite.internal.index.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class IsNodeFinishedRwTransactionsStartedBeforeResponseImpl implements IsNodeFinishedRwTransactionsStartedBeforeResponse, Cloneable {
    public static final short GROUP_TYPE = 12;

    public static final short TYPE = 1;

    @IgniteToStringInclude
    private final boolean finished;

    private IsNodeFinishedRwTransactionsStartedBeforeResponseImpl(boolean finished) {
        this.finished = finished;
    }

    @Override
    public boolean finished() {
        return finished;
    }

    @Override
    public MessageSerializer serializer() {
        return IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(IsNodeFinishedRwTransactionsStartedBeforeResponseImpl.class, this);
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
        var otherMessage = (IsNodeFinishedRwTransactionsStartedBeforeResponseImpl)other;
        return this.finished == otherMessage.finished;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.finished);
        return result;
    }

    @Override
    public IsNodeFinishedRwTransactionsStartedBeforeResponseImpl clone() {
        try {
            return (IsNodeFinishedRwTransactionsStartedBeforeResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder {
        private boolean finished;

        @Override
        public IsNodeFinishedRwTransactionsStartedBeforeResponseBuilder finished(boolean finished) {
            this.finished = finished;
            return this;
        }

        @Override
        public boolean finished() {
            return finished;
        }

        @Override
        public IsNodeFinishedRwTransactionsStartedBeforeResponse build() {
            return new IsNodeFinishedRwTransactionsStartedBeforeResponseImpl(finished);
        }
    }
}
