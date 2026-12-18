package dorito6.harvesthelper;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.Blocks;

public class treecutting {

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClientSide())

                return;

                System.out.println("blockbroken");

            if (state.is(BlockTags.LOGS) ) {
                System.out.println("treecut");
            }
        });
    }
}
