// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

/** NeoForge 1.21.1 bidirectional registrations: one handler for both flows, or a client/server pair. */
public final class LegacyPayloadRegistration {
    private LegacyPayloadRegistration() {
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar playBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super RegistryFriendlyByteBuf, T> codec, IPayloadHandler<T> handler) {
        return registrar.playBidirectional(type, codec, handler, handler);
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar playBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super RegistryFriendlyByteBuf, T> codec, IPayloadHandler<T> clientSide, IPayloadHandler<T> serverSide) {
        return registrar.playBidirectional(type, codec, serverSide, clientSide);
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar configurationBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super FriendlyByteBuf, T> codec, IPayloadHandler<T> handler) {
        return registrar.configurationBidirectional(type, codec, handler, handler);
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar configurationBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super FriendlyByteBuf, T> codec, IPayloadHandler<T> clientSide, IPayloadHandler<T> serverSide) {
        return registrar.configurationBidirectional(type, codec, serverSide, clientSide);
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar commonBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super FriendlyByteBuf, T> codec, IPayloadHandler<T> handler) {
        return registrar.commonBidirectional(type, codec, handler, handler);
    }

    public static <T extends CustomPacketPayload> PayloadRegistrar commonBidirectional(PayloadRegistrar registrar, CustomPacketPayload.Type<T> type,
            StreamCodec<? super FriendlyByteBuf, T> codec, IPayloadHandler<T> clientSide, IPayloadHandler<T> serverSide) {
        return registrar.commonBidirectional(type, codec, serverSide, clientSide);
    }
}
