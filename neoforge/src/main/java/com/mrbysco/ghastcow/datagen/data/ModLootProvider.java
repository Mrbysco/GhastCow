package com.mrbysco.ghastcow.datagen.data;

import com.mrbysco.ghastcow.registration.ModEntities;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.stream.Stream;

public class ModLootProvider {

	public static class ChocoEntityLoot extends EntityLootSubProvider {
		public ChocoEntityLoot(Context context) {
			super(FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		public void generate() {
			this.add(ModEntities.GHAST_COW.get(), LootTable.lootTable()
					.withPool(LootPool.lootPool().name("leather").setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.LEATHER)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 12)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							)
					)
					.withPool(LootPool.lootPool().name("beef").setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.COOKED_BEEF)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 12)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							)
					)
					.withPool(LootPool.lootPool().name("gunpowder").setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(Items.GUNPOWDER)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 10)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							)
					)
			);
		}

		@Override
		protected Stream<Holder.Reference<EntityType<?>>> getKnownEntityTypes() {
			return ModEntities.ENTITY_TYPES.getEntries().stream().map((regOb) -> (Holder.Reference<EntityType<?>>)regOb.asHolder());
		}
	}
}