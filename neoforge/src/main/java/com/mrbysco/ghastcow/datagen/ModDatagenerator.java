package com.mrbysco.ghastcow.datagen;

import com.mrbysco.ghastcow.datagen.client.ModLanguageProvider;
import com.mrbysco.ghastcow.datagen.data.ModLootProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber
public class ModDatagenerator {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(new LootTableProvider.SubProviderEntry(ModLootProvider.ChocoEntityLoot::new, LootContextParamSets.ENTITY));
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(ModLanguageProvider::new);
	}
}