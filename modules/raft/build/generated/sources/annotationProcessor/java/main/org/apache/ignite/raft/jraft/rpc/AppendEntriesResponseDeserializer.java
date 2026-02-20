package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class AppendEntriesResponseDeserializer implements MessageDeserializer<RpcRequests.AppendEntriesResponse> {
    private final AppendEntriesResponseBuilder msg;

    AppendEntriesResponseDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.appendEntriesResponse();
    }

    @Override
    public Class<RpcRequests.AppendEntriesResponse> klass() {
        return RpcRequests.AppendEntriesResponse.class;
    }

    @Override
    public RpcRequests.AppendEntriesResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("errorCode");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorCode(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                String tmp = reader.readString("errorMsg");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.errorMsg(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                long tmp = reader.readLong("lastLogIndex");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lastLogIndex(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                String tmp = reader.readString("leaderId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.leaderId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Long tmp = reader.readBoxedLong("maxObservableSafeTimeViolatedValue");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.maxObservableSafeTimeViolatedValue(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                boolean tmp = reader.readBoolean("success");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.success(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                long tmp = reader.readLong("term");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.term(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(RpcRequests.AppendEntriesResponse.class);
    }
}
