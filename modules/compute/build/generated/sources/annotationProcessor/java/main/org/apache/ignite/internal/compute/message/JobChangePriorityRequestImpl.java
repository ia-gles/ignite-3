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

public class JobChangePriorityRequestImpl implements JobChangePriorityRequest, Cloneable {
    public static final short GROUP_TYPE = 6;

    public static final short TYPE = 9;

    @IgniteToStringInclude
    private final UUID jobId;

    @IgniteToStringInclude
    private final int priority;

    private JobChangePriorityRequestImpl(UUID jobId, int priority) {
        this.jobId = jobId;
        this.priority = priority;
    }

    @Override
    public UUID jobId() {
        return jobId;
    }

    @Override
    public int priority() {
        return priority;
    }

    @Override
    public MessageSerializer serializer() {
        return JobChangePriorityRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(JobChangePriorityRequestImpl.class, this);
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
        var otherMessage = (JobChangePriorityRequestImpl)other;
        return Objects.equals(this.jobId, otherMessage.jobId) && this.priority == otherMessage.priority;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.priority, this.jobId);
        return result;
    }

    @Override
    public JobChangePriorityRequestImpl clone() {
        try {
            return (JobChangePriorityRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static JobChangePriorityRequestBuilder builder() {
        return new Builder();
    }

    private static class Builder implements JobChangePriorityRequestBuilder {
        private UUID jobId;

        private int priority;

        @Override
        public JobChangePriorityRequestBuilder jobId(UUID jobId) {
            Objects.requireNonNull(jobId, "jobId is not marked @Nullable");
            this.jobId = jobId;
            return this;
        }

        @Override
        public JobChangePriorityRequestBuilder priority(int priority) {
            this.priority = priority;
            return this;
        }

        @Override
        public UUID jobId() {
            return jobId;
        }

        @Override
        public int priority() {
            return priority;
        }

        @Override
        public JobChangePriorityRequest build() {
            return new JobChangePriorityRequestImpl(Objects.requireNonNull(jobId, "jobId is not marked @Nullable"), priority);
        }
    }
}
