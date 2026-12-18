package dorito6.harvesthelper;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.InteractionResult;

public class shoveldigging {

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClientSide())
                return;

            if (player.getXRot() < 45.0F)
                return;

            if ((player.getMainHandItem().getItem() instanceof ShovelItem) == false)
                return;

            if (state.is(BlockTags.MINEABLE_WITH_SHOVEL) == false)
                return;

             if (player.isCrouching() == false)
            return;
                
              System.out.println("shovelboii"); 


            for (int x = -1; x <= 1; x++) {
             for (int z = -1; z <= 1; z++) {

              if(x != 0 || z != 0) {
                 BlockPos targetPos = pos.offset(x, 0, z);

                     if (world.getBlockState(targetPos).is(BlockTags.MINEABLE_WITH_SHOVEL)) {
                  if (world.destroyBlock(targetPos, true)) {
                     player.getMainHandItem().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);

                     if ((player.getMainHandItem().getItem() instanceof ShovelItem) == false)
                        return;
                            }
                        }
                    }
                }
            }
        });
    }
}
