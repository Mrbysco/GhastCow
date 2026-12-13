package com.mrbysco.ghastcow;

import com.mrbysco.ghastcow.callback.LivingDeathCallback;
import com.mrbysco.ghastcow.config.GhowConfig;
import com.mrbysco.ghastcow.entity.GhastCow;
import com.mrbysco.ghastcow.registration.ModEntities;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.InteractionResult;

public class GhastCowFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.LOCAL, GhowConfig.commonSpec);
		ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID);

		CommonClass.init();

		FabricDefaultAttributeRegistry.register(ModEntities.GHAST_COW.get(), GhastCow.generateAttributes());

		LivingDeathCallback.EVENT.register((living, source) -> {
			CommonClass.onDeath(living, source);
			return InteractionResult.PASS;
		});
	}
}
