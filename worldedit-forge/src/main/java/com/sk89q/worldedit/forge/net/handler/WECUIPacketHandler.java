/*
 * WorldEdit, a Minecraft world manipulation toolkit
 * Copyright (C) sk89q <http://www.sk89q.com>
 * Copyright (C) WorldEdit team and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.sk89q.worldedit.forge.net.handler;

import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.forge.ForgePlayer;
import com.sk89q.worldedit.forge.ForgeWorldEdit;
import net.minecraft.server.level.ServerPlayer;
import java.nio.charset.StandardCharsets;
import static com.sk89q.worldedit.forge.ForgeAdapter.adaptPlayer;
import net.minecraft.resources.ResourceLocation;

public final class WECUIPacketHandler {

    private WECUIPacketHandler() {
    }

    private static final int PROTOCOL_VERSION = 1;


    public static void init() {
    }

    public static void onPacketData(HandlerPayload payload, net.neoforged.neoforge.network.handling.IPayloadContext context) {
        ServerPlayer player = ((net.minecraft.server.level.ServerPlayer) context.player());
        LocalSession session = ForgeWorldEdit.inst.getSession(player);
        String text = new net.minecraft.network.FriendlyByteBuf(io.netty.buffer.Unpooled.wrappedBuffer(payload.data())).toString(StandardCharsets.UTF_8);
        final ForgePlayer actor = adaptPlayer(player);
        session.handleCUIInitializationMessage(text, actor);
    }

    public record HandlerPayload(byte[] data) implements net.minecraft.network.protocol.common.custom.CustomPacketPayload {
        public static final Type<HandlerPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ForgeWorldEdit.MOD_ID, ForgeWorldEdit.CUI_PLUGIN_CHANNEL));
        public static final net.minecraft.network.codec.StreamCodec<net.minecraft.network.FriendlyByteBuf, HandlerPayload> STREAM_CODEC = net.minecraft.network.codec.StreamCodec.of(
            (buffer, payload) -> buffer.writeBytes(payload.data()),
            buffer -> {
                byte[] data = new byte[buffer.readableBytes()];
                buffer.readBytes(data);
                return new HandlerPayload(data);
            });

        @Override
        public Type<HandlerPayload> type() {
            return TYPE;
        }
    }

    @net.neoforged.fml.common.EventBusSubscriber(modid = "worldedit", bus = net.neoforged.fml.common.EventBusSubscriber.Bus.MOD)
    public static final class HandlerPayloadRegistration {
        @net.neoforged.bus.api.SubscribeEvent
        public static void register(net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent event) {
            event.registrar("1").optional().playBidirectional(HandlerPayload.TYPE, HandlerPayload.STREAM_CODEC,
                new net.neoforged.neoforge.network.handling.DirectionalPayloadHandler<>((payload, context) -> { }, WECUIPacketHandler::onPacketData));
        }
    }
}
