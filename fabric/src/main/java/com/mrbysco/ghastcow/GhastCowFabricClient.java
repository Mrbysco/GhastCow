package com.mrbysco.ghastcow;

import com.mrbysco.ghastcow.client.ClientClass;
import com.mrbysco.ghastcow.client.model.GhastCowModel;
import com.mrbysco.ghastcow.client.renderer.GhastCowRenderer;
import com.mrbysco.ghastcow.registration.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;

public class GhastCowFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WritableRegistry<EntityRendererProvider<?>> registry =
				(WritableRegistry<EntityRendererProvider<?>>) BuiltInClientRegistries.ENTITY_RENDERER;

		ModelLayerRegistry.registerModelLayer(ClientClass.GHAST_COW, GhastCowModel::createMesh);
		EntityRenderers.register(registry, ModEntities.GHAST_COW.get(), GhastCowRenderer::new);
	}
}
