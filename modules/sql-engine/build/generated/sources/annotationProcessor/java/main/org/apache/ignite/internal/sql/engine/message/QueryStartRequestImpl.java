package org.apache.ignite.internal.sql.engine.message;

import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.Cloneable;
import java.lang.Exception;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.marshal.MarshalledObject;
import org.apache.ignite.internal.network.serialization.marshal.UserObjectMarshaller;
import org.apache.ignite.internal.sql.engine.exec.TxAttributes;
import org.apache.ignite.internal.sql.engine.exec.mapping.FragmentDescription;
import org.apache.ignite.internal.tostring.IgniteToStringInclude;
import org.apache.ignite.internal.tostring.S;

public class QueryStartRequestImpl implements QueryStartRequest, Cloneable {
    public static final short GROUP_TYPE = 4;

    public static final short TYPE = 0;

    @IgniteToStringInclude
    private final int catalogVersion;

    @IgniteToStringInclude
    private final int executionToken;

    @IgniteToStringInclude
    private FragmentDescription fragmentDescription;

    private byte[] fragmentDescriptionByteArray;

    @IgniteToStringInclude
    private final long fragmentId;

    @IgniteToStringInclude
    private final HybridTimestamp operationTime;

    @IgniteToStringInclude
    private Object[] parameters;

    private byte[] parametersByteArray;

    @IgniteToStringInclude
    private final UUID queryId;

    @IgniteToStringInclude
    private final String root;

    @IgniteToStringInclude
    private final String timeZoneId;

    @IgniteToStringInclude
    private final HybridTimestamp timestamp;

    @IgniteToStringInclude
    private TxAttributes txAttributes;

    private byte[] txAttributesByteArray;

    @IgniteToStringInclude
    private final String username;

    private QueryStartRequestImpl(int catalogVersion, int executionToken,
            FragmentDescription fragmentDescription, byte[] fragmentDescriptionByteArray,
            long fragmentId, HybridTimestamp operationTime, Object[] parameters,
            byte[] parametersByteArray, UUID queryId, String root, String timeZoneId,
            HybridTimestamp timestamp, TxAttributes txAttributes, byte[] txAttributesByteArray,
            String username) {
        this.catalogVersion = catalogVersion;
        this.executionToken = executionToken;
        if (fragmentDescription == null && fragmentDescriptionByteArray == null) {
            throw new NullPointerException("fragmentDescription is not marked @Nullable");
        }
        this.fragmentDescription = fragmentDescription;
        this.fragmentDescriptionByteArray = fragmentDescriptionByteArray;
        this.fragmentId = fragmentId;
        this.operationTime = operationTime;
        if (parameters == null && parametersByteArray == null) {
            throw new NullPointerException("parameters is not marked @Nullable");
        }
        this.parameters = parameters;
        this.parametersByteArray = parametersByteArray;
        this.queryId = queryId;
        this.root = root;
        this.timeZoneId = timeZoneId;
        this.timestamp = timestamp;
        if (txAttributes == null && txAttributesByteArray == null) {
            throw new NullPointerException("txAttributes is not marked @Nullable");
        }
        this.txAttributes = txAttributes;
        this.txAttributesByteArray = txAttributesByteArray;
        this.username = username;
    }

    @Override
    public int catalogVersion() {
        return catalogVersion;
    }

    @Override
    public int executionToken() {
        return executionToken;
    }

    byte[] fragmentDescriptionByteArray() {
        return fragmentDescriptionByteArray;
    }

    @Override
    public FragmentDescription fragmentDescription() {
        return fragmentDescription;
    }

    @Override
    public long fragmentId() {
        return fragmentId;
    }

    @Override
    public HybridTimestamp operationTime() {
        return operationTime;
    }

    byte[] parametersByteArray() {
        return parametersByteArray;
    }

    @Override
    public Object[] parameters() {
        return parameters;
    }

    @Override
    public UUID queryId() {
        return queryId;
    }

    @Override
    public String root() {
        return root;
    }

    @Override
    public String timeZoneId() {
        return timeZoneId;
    }

    @Override
    public HybridTimestamp timestamp() {
        return timestamp;
    }

    byte[] txAttributesByteArray() {
        return txAttributesByteArray;
    }

    @Override
    public TxAttributes txAttributes() {
        return txAttributes;
    }

    @Override
    public String username() {
        return username;
    }

    @Override
    public MessageSerializer serializer() {
        return QueryStartRequestSerializer.INSTANCE;
    }

    @Override
    public short groupType() {
        return GROUP_TYPE;
    }

    @Override
    public String toString() {
        return S.toString(QueryStartRequestImpl.class, this);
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
        var otherMessage = (QueryStartRequestImpl)other;
        return Objects.equals(this.fragmentDescription, otherMessage.fragmentDescription) && Objects.equals(this.operationTime, otherMessage.operationTime) && Objects.equals(this.queryId, otherMessage.queryId) && Objects.equals(this.root, otherMessage.root) && Objects.equals(this.timeZoneId, otherMessage.timeZoneId) && Objects.equals(this.timestamp, otherMessage.timestamp) && Objects.equals(this.txAttributes, otherMessage.txAttributes) && Objects.equals(this.username, otherMessage.username) && Arrays.equals(this.parameters, otherMessage.parameters) && this.catalogVersion == otherMessage.catalogVersion && this.executionToken == otherMessage.executionToken && this.fragmentId == otherMessage.fragmentId;
    }

    @Override
    public int hashCode() {
        int result = 0;
        result = Objects.hash(this.catalogVersion, this.executionToken, this.fragmentId, this.fragmentDescription, this.operationTime, this.queryId, this.root, this.timeZoneId, this.timestamp, this.txAttributes, this.username);
        result = 31 * result + Arrays.hashCode(this.parameters);
        return result;
    }

    @Override
    public QueryStartRequestImpl clone() {
        try {
            return (QueryStartRequestImpl) super.clone();
        }
        catch (CloneNotSupportedException e) {
            // Never expected to be thrown because whole message class hierarchy implements clone();
            throw new AssertionError(e);
        }
    }

    public static QueryStartRequestBuilder builder() {
        return new Builder();
    }

    @Override
    public void prepareMarshal(IntSet usedDescriptors, Object marshallerObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        MarshalledObject fragmentDescriptionByteArraymo = marshaller.marshal(fragmentDescription);
        usedDescriptors.addAll(fragmentDescriptionByteArraymo.usedDescriptorIds());
        fragmentDescriptionByteArray = fragmentDescriptionByteArraymo.bytes();

        MarshalledObject parametersByteArraymo = marshaller.marshal(parameters);
        usedDescriptors.addAll(parametersByteArraymo.usedDescriptorIds());
        parametersByteArray = parametersByteArraymo.bytes();

        MarshalledObject txAttributesByteArraymo = marshaller.marshal(txAttributes);
        usedDescriptors.addAll(txAttributesByteArraymo.usedDescriptorIds());
        txAttributesByteArray = txAttributesByteArraymo.bytes();

    }

    @Override
    public void unmarshal(Object marshallerObj, Object descriptorsObj) throws Exception {
        UserObjectMarshaller marshaller = (UserObjectMarshaller) marshallerObj;
        fragmentDescription = marshaller.unmarshal(fragmentDescriptionByteArray, descriptorsObj);
        fragmentDescriptionByteArray = null;
        parameters = marshaller.unmarshal(parametersByteArray, descriptorsObj);
        parametersByteArray = null;
        txAttributes = marshaller.unmarshal(txAttributesByteArray, descriptorsObj);
        txAttributesByteArray = null;
    }

    private static class Builder implements QueryStartRequestBuilder {
        private int catalogVersion;

        private int executionToken;

        private FragmentDescription fragmentDescription;

        private byte[] fragmentDescriptionByteArray;

        private long fragmentId;

        private HybridTimestamp operationTime;

        private Object[] parameters;

        private byte[] parametersByteArray;

        private UUID queryId;

        private String root;

        private String timeZoneId;

        private HybridTimestamp timestamp;

        private TxAttributes txAttributes;

        private byte[] txAttributesByteArray;

        private String username;

        @Override
        public QueryStartRequestBuilder catalogVersion(int catalogVersion) {
            this.catalogVersion = catalogVersion;
            return this;
        }

        @Override
        public QueryStartRequestBuilder executionToken(int executionToken) {
            this.executionToken = executionToken;
            return this;
        }

        @Override
        public QueryStartRequestBuilder fragmentDescription(
                FragmentDescription fragmentDescription) {
            Objects.requireNonNull(fragmentDescription, "fragmentDescription is not marked @Nullable");
            this.fragmentDescription = fragmentDescription;
            return this;
        }

        @Override
        public QueryStartRequestBuilder fragmentDescriptionByteArray(
                byte[] fragmentDescriptionByteArray) {
            this.fragmentDescriptionByteArray = fragmentDescriptionByteArray;
            return this;
        }

        @Override
        public QueryStartRequestBuilder fragmentId(long fragmentId) {
            this.fragmentId = fragmentId;
            return this;
        }

        @Override
        public QueryStartRequestBuilder operationTime(HybridTimestamp operationTime) {
            Objects.requireNonNull(operationTime, "operationTime is not marked @Nullable");
            this.operationTime = operationTime;
            return this;
        }

        @Override
        public QueryStartRequestBuilder parameters(Object[] parameters) {
            Objects.requireNonNull(parameters, "parameters is not marked @Nullable");
            this.parameters = parameters;
            return this;
        }

        @Override
        public QueryStartRequestBuilder parametersByteArray(byte[] parametersByteArray) {
            this.parametersByteArray = parametersByteArray;
            return this;
        }

        @Override
        public QueryStartRequestBuilder queryId(UUID queryId) {
            Objects.requireNonNull(queryId, "queryId is not marked @Nullable");
            this.queryId = queryId;
            return this;
        }

        @Override
        public QueryStartRequestBuilder root(String root) {
            Objects.requireNonNull(root, "root is not marked @Nullable");
            this.root = root;
            return this;
        }

        @Override
        public QueryStartRequestBuilder timeZoneId(String timeZoneId) {
            Objects.requireNonNull(timeZoneId, "timeZoneId is not marked @Nullable");
            this.timeZoneId = timeZoneId;
            return this;
        }

        @Override
        public QueryStartRequestBuilder timestamp(HybridTimestamp timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Override
        public QueryStartRequestBuilder txAttributes(TxAttributes txAttributes) {
            Objects.requireNonNull(txAttributes, "txAttributes is not marked @Nullable");
            this.txAttributes = txAttributes;
            return this;
        }

        @Override
        public QueryStartRequestBuilder txAttributesByteArray(byte[] txAttributesByteArray) {
            this.txAttributesByteArray = txAttributesByteArray;
            return this;
        }

        @Override
        public QueryStartRequestBuilder username(String username) {
            this.username = username;
            return this;
        }

        @Override
        public int catalogVersion() {
            return catalogVersion;
        }

        @Override
        public int executionToken() {
            return executionToken;
        }

        @Override
        public FragmentDescription fragmentDescription() {
            return fragmentDescription;
        }

        @Override
        public byte[] fragmentDescriptionByteArray() {
            return fragmentDescriptionByteArray;
        }

        @Override
        public long fragmentId() {
            return fragmentId;
        }

        @Override
        public HybridTimestamp operationTime() {
            return operationTime;
        }

        @Override
        public Object[] parameters() {
            return parameters;
        }

        @Override
        public byte[] parametersByteArray() {
            return parametersByteArray;
        }

        @Override
        public UUID queryId() {
            return queryId;
        }

        @Override
        public String root() {
            return root;
        }

        @Override
        public String timeZoneId() {
            return timeZoneId;
        }

        @Override
        public HybridTimestamp timestamp() {
            return timestamp;
        }

        @Override
        public TxAttributes txAttributes() {
            return txAttributes;
        }

        @Override
        public byte[] txAttributesByteArray() {
            return txAttributesByteArray;
        }

        @Override
        public String username() {
            return username;
        }

        @Override
        public QueryStartRequest build() {
            return new QueryStartRequestImpl(catalogVersion, executionToken, fragmentDescription, fragmentDescriptionByteArray, fragmentId, Objects.requireNonNull(operationTime, "operationTime is not marked @Nullable"), parameters, parametersByteArray, Objects.requireNonNull(queryId, "queryId is not marked @Nullable"), Objects.requireNonNull(root, "root is not marked @Nullable"), Objects.requireNonNull(timeZoneId, "timeZoneId is not marked @Nullable"), timestamp, txAttributes, txAttributesByteArray, username);
        }
    }
}
