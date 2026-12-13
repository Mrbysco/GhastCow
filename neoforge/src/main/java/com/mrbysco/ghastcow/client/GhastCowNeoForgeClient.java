package com.mrbysco.ghastcow.client;

import com.mrbysco.ghastcow.Constants;
import com.mrbysco.ghastcow.client.model.GhastCowModel;
import com.mrbysco.ghastcow.client.renderer.GhastCowRenderer;
import com.mrbysco.ghastcow.registration.ModEntities;
import com.mrbysco.ghastcow.registration.RegistryObject;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class GhastCowNeoForgeClient {
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Constants.MOD_ID);

	public GhastCowNeoForgeClient(IEventBus eventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
		eventBus.addListener(GhastCowNeoForgeClient::registerLayerDefinitions);

		ENTITY_RENDERS.register(eventBus);
	}

	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ClientClass.GHAST_COW, GhastCowModel::createMesh);
	}

	public static DeferredHolder<?, ?> GHAST_COW = registerRenderer(ModEntities.GHAST_COW, GhastCowRenderer::new);


	public static <E extends Entity> DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<E>> registerRenderer(
			RegistryObject<? extends EntityType<? extends E>> registryObject, EntityRendererProvider<E> provider) {
		return ENTITY_RENDERS.register(registryObject.getId().getPath(), () -> provider);
	}
}
