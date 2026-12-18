package dorito6.harvesthelper;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class treecutting {

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClientSide())
                return;

            if (player.isCrouching() == false)
            return;

            if (player.getMainHandItem().getItem() != Items.WOODEN_AXE && player.getMainHandItem().getItem() != Items.STONE_AXE && player.getMainHandItem().getItem() != Items.GOLDEN_AXE && player.getMainHandItem().getItem() != Items.IRON_AXE && player.getMainHandItem().getItem() != Items.DIAMOND_AXE && player.getMainHandItem().getItem() != Items.NETHERITE_AXE)
				return;

                System.out.println("blockbroken");

            if (state.is(BlockTags.LOGS) ) {
                System.out.println("treecut");
            }
        });
    }
}
