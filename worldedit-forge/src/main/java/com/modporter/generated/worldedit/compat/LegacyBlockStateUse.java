package com.modporter.generated.worldedit.compat;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Forge 1.20.1's BlockState#use dispatch on the split 1.21 interaction API. */
public final class LegacyBlockStateUse {
    private LegacyBlockStateUse() {
    }

    public static InteractionResult use(
        BlockState state,
        Level level,
        Player player,
        InteractionHand hand,
        BlockHitResult hit
    ) {
        java.util.Objects.requireNonNull(state);
        ItemStack stack = player.getItemInHand(hand);
        InteractionResult itemResult = state.useItemOn(stack, level, player, hand, hit);
        if (com.modporter.generated.worldedit.v2612.world.LegacyInteractionResults.isItem(itemResult, com.modporter.generated.worldedit.v2612.world.LegacyInteractionResults.LegacyItem.PASS_TO_DEFAULT_BLOCK_INTERACTION)) {
            return state.useWithoutItem(level, player, hit);
        }
        return com.modporter.generated.worldedit.v2612.world.LegacyInteractionResults.result(itemResult);
    }
}
