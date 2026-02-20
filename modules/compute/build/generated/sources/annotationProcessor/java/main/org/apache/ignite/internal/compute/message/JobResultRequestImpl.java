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

public class JobResultRequestImpl implements JobResultRequest, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 3;

    @IgniteToStringInclude
    private final UUID jobId;

    private JobResultRequestImpl(UUID jobId) {
        this.jobId = jobId;
    }

    @Override
    public UUID jobId() {
        return jobId;
    }

    @Override
    public MessageSerializer serializer() {
        return JobResultRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobResultRequestImpl.class, this);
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
        var otherMessage = (JobResultRequestImpl)other;
        return Objects.equals(this.jobId, otherMessage.jobId);
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.jobId);
        return result;
    }

    @Override
    public JobResultRequestImpl clone() {
        try {
            return (JobResultRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobResultRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements JobResultRequestBuilder {
        private UUID jobId;

        @Override
        public JobResultRequestBuilder jobId(UUID jobId) {
            Objects.requireNonNull(jobId, "jobId is not marked @Nullable");
            this.jobId = jobId;
            return this;
        }

        @Override
        public UUID jobId() {
            return jobId;
        }

        @Override
        public JobResultRequest build() {
            return new JobResultRequestImpl(Objects.requireNonNull(jobId, "jobId is not marked @Nullable"));
        }
    }
}
