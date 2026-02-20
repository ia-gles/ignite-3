package org.apache.ignite.internal.metastorage.dsl;

public interface CompoundConditionBuilder {
    CompoundConditionBuilder leftCondition(Condition leftCondition);

    Condition leftCondition();

    CompoundConditionBuilder rightCondition(Condition rightCondition);

    Condition rightCondition();

    CompoundConditionBuilder type(CompoundConditionType type);

    CompoundConditionType type();

    CompoundCondition build();
}
