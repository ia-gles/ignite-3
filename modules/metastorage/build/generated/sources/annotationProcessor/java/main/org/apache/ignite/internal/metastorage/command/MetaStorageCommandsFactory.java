package org.apache.ignite.internal.metastorage.command;

public class MetaStorageCommandsFactory {
    public EvictIdempotentCommandsCacheCommandBuilder evictIdempotentCommandsCacheCommand() {
        return EvictIdempotentCommandsCacheCommandImpl.builder();
    }

    public GetPrefixCommandBuilder getPrefixCommand() {
        return GetPrefixCommandImpl.builder();
    }

    public InvokeCommandBuilder invokeCommand() {
        return InvokeCommandImpl.builder();
    }

    public GetRangeCommandBuilder getRangeCommand() {
        return GetRangeCommandImpl.builder();
    }

    public GetCommandBuilder getCommand() {
        return GetCommandImpl.builder();
    }

    public GetChecksumCommandBuilder getChecksumCommand() {
        return GetChecksumCommandImpl.builder();
    }

    public GetAllCommandBuilder getAllCommand() {
        return GetAllCommandImpl.builder();
    }

    public RemoveByPrefixCommandBuilder removeByPrefixCommand() {
        return RemoveByPrefixCommandImpl.builder();
    }

    public SyncTimeCommandBuilder syncTimeCommand() {
        return SyncTimeCommandImpl.builder();
    }

    public RemoveCommandBuilder removeCommand() {
        return RemoveCommandImpl.builder();
    }

    public GetCurrentRevisionsCommandBuilder getCurrentRevisionsCommand() {
        return GetCurrentRevisionsCommandImpl.builder();
    }

    public PutCommandBuilder putCommand() {
        return PutCommandImpl.builder();
    }

    public CompactionCommandBuilder compactionCommand() {
        return CompactionCommandImpl.builder();
    }

    public PutAllCommandBuilder putAllCommand() {
        return PutAllCommandImpl.builder();
    }

    public MultiInvokeCommandBuilder multiInvokeCommand() {
        return MultiInvokeCommandImpl.builder();
    }

    public RemoveAllCommandBuilder removeAllCommand() {
        return RemoveAllCommandImpl.builder();
    }
}
