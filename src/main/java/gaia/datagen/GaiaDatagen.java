package gaia.datagen;

import gaia.datagen.client.GaiaLanguage;
import gaia.datagen.client.GaiaModels;
import gaia.datagen.client.GaiaSoundProvider;
import gaia.datagen.server.GaiaAdvancementProvider;
import gaia.datagen.server.GaiaBiomeModifiers;
import gaia.datagen.server.GaiaBlockTags;
import gaia.datagen.server.GaiaEntityTags;
import gaia.datagen.server.GaiaItemTags;
import gaia.datagen.server.GaiaLoot;
import gaia.datagen.server.GaiaRecipes;
import gaia.registry.GaiaIntProviders;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class GaiaDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, GaiaBiomeModifiers::bootstrap);
		event.add(Registries.CONTEXT_INT_PROVIDER, GaiaIntProviders::bootstrap);
		event.advancement(GaiaAdvancementProvider.GaiaAdvancementGenerator::new);
		event.recipe(GaiaRecipes::new);
		event.lootTable(
				new LootTableProvider.SubProviderEntry(GaiaLoot.GaiaBlockTables::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(GaiaLoot.GaiaEntityLoot::new, LootContextParamSets.ENTITY),
				new LootTableProvider.SubProviderEntry(GaiaLoot.GaiaBoxLoot::new, LootContextParamSets.GIFT)
		);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(GaiaBlockTags::new);
		event.createProvider(GaiaItemTags::new);
		event.createProvider(GaiaEntityTags::new);

		event.createProvider(GaiaLanguage::new);
		event.createProvider(GaiaSoundProvider::new);
		event.createProvider(GaiaModels::new);
//		if (ModList.get().isLoaded("patchouli"))
//			event.createProvider(true, new gaia.datagen.client.compat.GaiaPatchouliProvider(packOutput, lookupProvider));

	}
}
