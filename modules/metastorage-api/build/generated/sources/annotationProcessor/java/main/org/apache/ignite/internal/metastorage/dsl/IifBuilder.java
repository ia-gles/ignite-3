package org.apache.ignite.internal.metastorage.dsl;

public interface IifBuilder {
    IifBuilder andThen(Statement andThen);

    Statement andThen();

    IifBuilder condition(Condition condition);

    Condition condition();

    IifBuilder orElse(Statement orElse);

    Statement orElse();

    Iif build();
}
