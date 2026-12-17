package dorito6.harvesthelper;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;

public class Main implements ModInitializer {
	@Override
	public void onInitialize() {
		System.out.println("ITWORKS");
	
	UseBlockCallback.EVENT.register((player, world, hand, hit)->{
		if(world.isClientSide()) return InteractionResult.PASS;
		if(InteractionHand.OFF_HAND == hand) return InteractionResult.PASS;
       System.out.println("hit");
	   return InteractionResult.PASS;
	});
}
}