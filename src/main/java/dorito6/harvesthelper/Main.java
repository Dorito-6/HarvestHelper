package dorito6.harvesthelper;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;

public class Main implements ModInitializer {
	@Override
	public void onInitialize() {
		System.out.println("ITWORKS");
	
	UseBlockCallback.EVENT.register((player, world, hand, hit)->{
       System.out.println("hit");
	   return InteractionResult.PASS;
	});
}
}