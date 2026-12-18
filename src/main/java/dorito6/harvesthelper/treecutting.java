package dorito6.harvesthelper;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class treecutting {

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClientSide())
                return;
               System.out.println("blockbroken");
            if (player.isCrouching() == false)
            return;

            if (player.getMainHandItem().getItem() != Items.WOODEN_AXE && player.getMainHandItem().getItem() != Items.STONE_AXE && player.getMainHandItem().getItem() != Items.GOLDEN_AXE && player.getMainHandItem().getItem() != Items.IRON_AXE && player.getMainHandItem().getItem() != Items.DIAMOND_AXE && player.getMainHandItem().getItem() != Items.NETHERITE_AXE)
				return;


            if (state.is(BlockTags.LOGS) ) {
                System.out.println("treecut");

                BlockPos above = pos.above();
                BlockState aboveState = world.getBlockState(above);
                if (aboveState.is(BlockTags.LOGS)) {
                System.out.println("log abovE");

                BlockPos currentPos = pos.above();
                int count = 0;       

                while (world.getBlockState(currentPos).is(BlockTags.LOGS) && count < 100) {
                       world.destroyBlock(currentPos, true);
                       currentPos = currentPos.above();
                        count++;
                        player.getMainHandItem().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    }
                    System.out.println(count);
                } 
            }
        });
    }
}
