package org.apache.ignite.internal.sql.engine.message;

import java.util.UUID;

public interface QueryCloseMessageBuilder {
    QueryCloseMessageBuilder executionToken(int executionToken);

    int executionToken();

    QueryCloseMessageBuilder queryId(UUID queryId);

    UUID queryId();

    QueryCloseMessage build();
}
