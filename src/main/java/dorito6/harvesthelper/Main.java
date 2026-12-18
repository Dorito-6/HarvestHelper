package dorito6.harvesthelper;
import java.util.List;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public class Main implements ModInitializer {
	@Override
	public void onInitialize() {
		System.out.println("ITWORKS");

		UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
			if (world.isClientSide())
				return InteractionResult.PASS;
			if (InteractionHand.OFF_HAND == hand)
				return InteractionResult.PASS;
			 if (player.isCrouching())
				return InteractionResult.PASS;
			if (player.getMainHandItem().getItem() != Items.WOODEN_HOE && player.getMainHandItem().getItem() != Items.STONE_HOE && player.getMainHandItem().getItem() != Items.GOLDEN_HOE && player.getMainHandItem().getItem() != Items.IRON_HOE && player.getMainHandItem().getItem() != Items.DIAMOND_HOE && player.getMainHandItem().getItem() != Items.NETHERITE_HOE)
				return InteractionResult.PASS;

			System.out.println("hit");

			BlockPos whererublocky = hit.getBlockPos();
			BlockState whatrublocky = world.getBlockState(whererublocky);
			if (whatrublocky.getBlock() instanceof net.minecraft.world.level.block.CropBlock) { 
					System.out.println("cropblock");

                    if(whatrublocky.getBlock() == Blocks.WHEAT || whatrublocky.getBlock() == Blocks.CARROTS || whatrublocky.getBlock() == Blocks.POTATOES){

					 
					if (whatrublocky.getValue(net.minecraft.world.level.block.CropBlock.AGE) == net.minecraft.world.level.block.CropBlock.MAX_AGE){
						System.out.println("grownboi");

						BlockState babyboi = whatrublocky.setValue(net.minecraft.world.level.block.CropBlock.AGE, 0);
						world.setBlockAndUpdate(whererublocky, babyboi);
                        
						List<ItemStack> drops = Block.getDrops(whatrublocky, (ServerLevel) world, whererublocky, null);
                          System.out.println(drops);

						  Item seedItem = Items.WHEAT_SEEDS;

						  if (whatrublocky.is(Blocks.WHEAT)){
							seedItem = Items.WHEAT_SEEDS;
						  }
						  else if (whatrublocky.is(Blocks.CARROTS)){
							seedItem = Items.CARROT;
						  }
						  else if (whatrublocky.is(Blocks.POTATOES)){
							seedItem = Items.POTATO;
						  }	

						  

						  for (ItemStack drop : drops) {
							if (drop.is(seedItem)) {
						       drop.shrink(1);
							   break;
							}
						}
						 System.out.println(drops);
						 
						  for (ItemStack drop : drops) {
						     player.getInventory().add(drop);
						}

						world.playSound(null, whererublocky, whatrublocky.getSoundType().getBreakSound(), player.getSoundSource(), 1.0F, 1.0F);
                        ((ServerLevel)world).sendParticles(ParticleTypes.HAPPY_VILLAGER, whererublocky.getX() + 0.5D, whererublocky.getY() + 0.5D, whererublocky.getZ() + 0.5D, 6, 0.3D, 0.2D, 0.3D, 0.2D);
						
						player.getMainHandItem().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
						return InteractionResult.SUCCESS;

					}
				}
			}

			return InteractionResult.PASS;
		});

		treecutting.register();
		shoveldigging.register();
	}
}
