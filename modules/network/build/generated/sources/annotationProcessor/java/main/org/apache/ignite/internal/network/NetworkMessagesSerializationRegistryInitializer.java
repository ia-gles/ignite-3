package org.apache.ignite.internal.network;

import java.lang.Override;
import org.apache.ignite.internal.network.message.ClassDescriptorListMessageImpl;
import org.apache.ignite.internal.network.message.ClassDescriptorListMessageSerializationFactory;
import org.apache.ignite.internal.network.message.ClassDescriptorMessageImpl;
import org.apache.ignite.internal.network.message.ClassDescriptorMessageSerializationFactory;
import org.apache.ignite.internal.network.message.ClusterNodeMessageImpl;
import org.apache.ignite.internal.network.message.ClusterNodeMessageSerializationFactory;
import org.apache.ignite.internal.network.message.FieldDescriptorMessageImpl;
import org.apache.ignite.internal.network.message.FieldDescriptorMessageSerializationFactory;
import org.apache.ignite.internal.network.message.InvokeRequestImpl;
import org.apache.ignite.internal.network.message.InvokeRequestSerializationFactory;
import org.apache.ignite.internal.network.message.InvokeResponseImpl;
import org.apache.ignite.internal.network.message.InvokeResponseSerializationFactory;
import org.apache.ignite.internal.network.message.ScaleCubeMessageImpl;
import org.apache.ignite.internal.network.message.ScaleCubeMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.AcknowledgementMessageImpl;
import org.apache.ignite.internal.network.recovery.message.AcknowledgementMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.HandshakeFinishMessageImpl;
import org.apache.ignite.internal.network.recovery.message.HandshakeFinishMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.HandshakeRejectedMessageImpl;
import org.apache.ignite.internal.network.recovery.message.HandshakeRejectedMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.HandshakeStartMessageImpl;
import org.apache.ignite.internal.network.recovery.message.HandshakeStartMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.HandshakeStartResponseMessageImpl;
import org.apache.ignite.internal.network.recovery.message.HandshakeStartResponseMessageSerializationFactory;
import org.apache.ignite.internal.network.recovery.message.ProbeMessageImpl;
import org.apache.ignite.internal.network.recovery.message.ProbeMessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class NetworkMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new NetworkMessagesFactory();

        registry.registerFactory(HandshakeRejectedMessageImpl.GROUP_TYPE, HandshakeRejectedMessageImpl.TYPE, new HandshakeRejectedMessageSerializationFactory(messageFactory));
        registry.registerFactory(ProbeMessageImpl.GROUP_TYPE, ProbeMessageImpl.TYPE, new ProbeMessageSerializationFactory(messageFactory));
        registry.registerFactory(AcknowledgementMessageImpl.GROUP_TYPE, AcknowledgementMessageImpl.TYPE, new AcknowledgementMessageSerializationFactory(messageFactory));
        registry.registerFactory(ClassDescriptorListMessageImpl.GROUP_TYPE, ClassDescriptorListMessageImpl.TYPE, new ClassDescriptorListMessageSerializationFactory(messageFactory));
        registry.registerFactory(HandshakeStartMessageImpl.GROUP_TYPE, HandshakeStartMessageImpl.TYPE, new HandshakeStartMessageSerializationFactory(messageFactory));
        registry.registerFactory(HandshakeFinishMessageImpl.GROUP_TYPE, HandshakeFinishMessageImpl.TYPE, new HandshakeFinishMessageSerializationFactory(messageFactory));
        registry.registerFactory(InvokeRequestImpl.GROUP_TYPE, InvokeRequestImpl.TYPE, new InvokeRequestSerializationFactory(messageFactory));
        registry.registerFactory(InvokeResponseImpl.GROUP_TYPE, InvokeResponseImpl.TYPE, new InvokeResponseSerializationFactory(messageFactory));
        registry.registerFactory(ClassDescriptorMessageImpl.GROUP_TYPE, ClassDescriptorMessageImpl.TYPE, new ClassDescriptorMessageSerializationFactory(messageFactory));
        registry.registerFactory(ScaleCubeMessageImpl.GROUP_TYPE, ScaleCubeMessageImpl.TYPE, new ScaleCubeMessageSerializationFactory(messageFactory));
        registry.registerFactory(HandshakeStartResponseMessageImpl.GROUP_TYPE, HandshakeStartResponseMessageImpl.TYPE, new HandshakeStartResponseMessageSerializationFactory(messageFactory));
        registry.registerFactory(ClusterNodeMessageImpl.GROUP_TYPE, ClusterNodeMessageImpl.TYPE, new ClusterNodeMessageSerializationFactory(messageFactory));
        registry.registerFactory(FieldDescriptorMessageImpl.GROUP_TYPE, FieldDescriptorMessageImpl.TYPE, new FieldDescriptorMessageSerializationFactory(messageFactory));
    }
}
