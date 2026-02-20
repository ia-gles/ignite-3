package org.apache.ignite.raft.jraft.rpc;

import java.lang.Cloneable;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class AppendEntriesResponseImpl implements RpcRequests.AppendEntriesResponse, Cloneable {
    public static final short GROUP_TYPE = 3;

    public static final short TYPE = 3009;

    @IgniteToStringInclude
    private final int errorCode;

    @IgniteToStringInclude
    private final String errorMsg;

    @IgniteToStringInclude
    private final long lastLogIndex;

    @IgniteToStringInclude
    private final String leaderId;

    @IgniteToStringInclude
    private final Long maxObservableSafeTimeViolatedValue;

    @IgniteToStringInclude
    private final boolean success;

    @IgniteToStringInclude
    private final long term;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    private AppendEntriesResponseImpl(int errorCode, String errorMsg, long lastLogIndex,
            String leaderId, Long maxObservableSafeTimeViolatedValue, boolean success, long term,
            HybridTimestamp timestamp) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.lastLogIndex = lastLogIndex;
        this.leaderId = leaderId;
        this.maxObservableSafeTimeViolatedValue = maxObservableSafeTimeViolatedValue;
        this.success = success;
        this.term = term;
        this.timestamp = timestamp;
    }

    @Override
    public int errorCode() {
        return errorCode;
    }

    @Override
    public String errorMsg() {
        return errorMsg;
    }

    @Override
    public long lastLogIndex() {
        return lastLogIndex;
    }

    @Override
    public String leaderId() {
        return leaderId;
    }

    @Override
    public Long maxObservableSafeTimeViolatedValue() {
        return maxObservableSafeTimeViolatedValue;
    }

    @Override
    public boolean success() {
        return success;
    }

    @Override
    public long term() {
        return term;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    @Override
    public MessageSerializer serializer() {
        return AppendEntriesResponseSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(AppendEntriesResponseImpl.class, this);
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
        var otherMessage = (AppendEntriesResponseImpl)other;
        return Objects.equals(this.errorMsg, otherMessage.errorMsg) && Objects.equals(this.leaderId, otherMessage.leaderId) && Objects.equals(this.maxObservableSafeTimeViolatedValue, otherMessage.maxObservableSafeTimeViolatedValue) && Objects.equals(this.timestamp, otherMessage.timestamp) && this.errorCode == otherMessage.errorCode && this.lastLogIndex == otherMessage.lastLogIndex && this.success == otherMessage.success && this.term == otherMessage.term;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.errorCode, this.lastLogIndex, this.success, this.term, this.errorMsg, this.leaderId, this.maxObservableSafeTimeViolatedValue, this.timestamp);
        return result;
    }

    @Override
    public AppendEntriesResponseImpl clone() {
        try {
            return (AppendEntriesResponseImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static AppendEntriesResponseBuilder builder() {
        return new Builder();
    }

    private static class Builder implements AppendEntriesResponseBuilder {
        private int errorCode;

        private String errorMsg;

        private long lastLogIndex;

        private String leaderId;

        private Long maxObservableSafeTimeViolatedValue;

        private boolean success;

        private long term;

        private HybridTimestamp timestamp;

        @Override
        public AppendEntriesResponseBuilder errorCode(int errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder lastLogIndex(long lastLogIndex) {
            this.lastLogIndex = lastLogIndex;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder leaderId(String leaderId) {
            this.leaderId = leaderId;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder maxObservableSafeTimeViolatedValue(
                Long maxObservableSafeTimeViolatedValue) {
            this.maxObservableSafeTimeViolatedValue = maxObservableSafeTimeViolatedValue;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder term(long term) {
            this.term = term;
            return this;
        }

        @Override
        public AppendEntriesResponseBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public int errorCode() {
            return errorCode;
        }

        @Override
        public String errorMsg() {
            return errorMsg;
        }

        @Override
        public long lastLogIndex() {
            return lastLogIndex;
        }

        @Override
        public String leaderId() {
            return leaderId;
        }

        @Override
        public Long maxObservableSafeTimeViolatedValue() {
            return maxObservableSafeTimeViolatedValue;
        }

        @Override
        public boolean success() {
            return success;
        }

        @Override
        public long term() {
            return term;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public RpcRequests.AppendEntriesResponse build() {
            return new AppendEntriesResponseImpl(errorCode, errorMsg, lastLogIndex, leaderId, maxObservableSafeTimeViolatedValue, success, term, timestamp);
        }
    }
}
