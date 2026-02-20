package org.apache.ignite.internal.raft.configuration;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see LogStorageBudgetConfigurationSchema
 */
public interface LogStorageBudgetChange extends LogStorageBudgetView {
    <T extends LogStorageBudgetChange & PolymorphicChange> T convert(Class<T> changeClass);

    LogStorageBudgetChange convert(String polymorphicTypeId);
}
