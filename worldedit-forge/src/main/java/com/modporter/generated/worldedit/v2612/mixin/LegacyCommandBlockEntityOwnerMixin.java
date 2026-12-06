// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.mixin;

import net.minecraft.world.level.block.entity.CommandBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Binds a command block entity's command block to it: 1.21.1 read the entity's level and position through the block. */
@Mixin(CommandBlockEntity.class)
public abstract class LegacyCommandBlockEntityOwnerMixin {
    @Inject(method = "<init>(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V", at = @At("RETURN"))
    private void modporter$bindCommandBlockOwner(CallbackInfo callback) {
        CommandBlockEntity entity = (CommandBlockEntity) (Object) this;
        ((com.modporter.generated.worldedit.v2612.commands.LegacyCommandBlockOwner) entity.getCommandBlock()).modporter$bindOwner(entity);
    }
}
