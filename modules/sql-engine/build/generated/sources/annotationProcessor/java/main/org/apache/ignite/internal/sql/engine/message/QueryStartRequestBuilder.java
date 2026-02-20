package org.apache.ignite.internal.sql.engine.message;

import java.lang.Object;
import java.lang.String;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.sql.engine.exec.TxAttributes;
import org.apache.ignite.internal.sql.engine.exec.mapping.FragmentDescription;
import org.jetbrains.annotations.Nullable;

public interface QueryStartRequestBuilder {
    QueryStartRequestBuilder catalogVersion(int catalogVersion);

    int catalogVersion();

    QueryStartRequestBuilder executionToken(int executionToken);

    int executionToken();

    QueryStartRequestBuilder fragmentDescription(FragmentDescription fragmentDescription);

    FragmentDescription fragmentDescription();

    QueryStartRequestBuilder fragmentId(long fragmentId);

    long fragmentId();

    QueryStartRequestBuilder operationTime(HybridTimestamp operationTime);

    HybridTimestamp operationTime();

    QueryStartRequestBuilder parameters(Object[] parameters);

    Object[] parameters();

    QueryStartRequestBuilder queryId(UUID queryId);

    UUID queryId();

    QueryStartRequestBuilder root(String root);

    String root();

    QueryStartRequestBuilder timeZoneId(String timeZoneId);

    String timeZoneId();

    QueryStartRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    QueryStartRequestBuilder txAttributes(TxAttributes txAttributes);

    TxAttributes txAttributes();

    QueryStartRequestBuilder username(@Nullable String username);

    @Nullable String username();

    QueryStartRequestBuilder fragmentDescriptionByteArray(byte[] fragmentDescriptionByteArray);

    byte[] fragmentDescriptionByteArray();

    QueryStartRequestBuilder parametersByteArray(byte[] parametersByteArray);

    byte[] parametersByteArray();

    QueryStartRequestBuilder txAttributesByteArray(byte[] txAttributesByteArray);

    byte[] txAttributesByteArray();

    QueryStartRequest build();
}
