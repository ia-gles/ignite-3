package org.apache.ignite.internal.compute.message;

import java.lang.Cloneable;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class JobCancelRequestImpl implements JobCancelRequest, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 7;

    @IgniteToStringInclude
    private final UUID jobId;

    private JobCancelRequestImpl(UUID jobId) {
        this.jobId = jobId;
    }

    @Override
    public UUID jobId() {
        return jobId;
    }

    @Override
    public MessageSerializer serializer() {
        return JobCancelRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobCancelRequestImpl.class, this);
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
        var otherMessage = (JobCancelRequestImpl)other;
        return Objects.equals(this.jobId, otherMessage.jobId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.jobId);
        return result;
    }

    @Override
    public JobCancelRequestImpl clone() {
        try {
            return (JobCancelRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobCancelRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements JobCancelRequestBuilder {
        private UUID jobId;

        @Override
        public JobCancelRequestBuilder jobId(UUID jobId) {
            Objects.requireNonNull(jobId, "jobId is not marked @Nullable");
            this.jobId = jobId;
            return this;
        }

        @Override
        public UUID jobId() {
            return jobId;
        }

        @Override
        public JobCancelRequest build() {
            return new JobCancelRequestImpl(Objects.requireNonNull(jobId, "jobId is not marked @Nullable"));
        }
    }
}
