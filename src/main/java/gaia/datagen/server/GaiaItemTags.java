package gaia.datagen.server;

import gaia.GrimoireOfGaia;
import gaia.registry.GaiaRegistry;
import gaia.registry.GaiaTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class GaiaItemTags extends ItemTagsProvider {
	public static final TagKey<Item> HEAD = ItemTags.create(Identifier.fromNamespaceAndPath("curios", "head"));
	public static final TagKey<Item> BODY = ItemTags.create(Identifier.fromNamespaceAndPath("curios", "body"));
	public static final TagKey<Item> HANDS = ItemTags.create(Identifier.fromNamespaceAndPath("curios", "hands"));
	public static final TagKey<Item> NECKLACE = ItemTags.create(Identifier.fromNamespaceAndPath("curios", "necklace"));
	public static final TagKey<Item> RING = ItemTags.create(Identifier.fromNamespaceAndPath("curios", "ring"));

	public GaiaItemTags(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(packOutput, lookupProvider, GrimoireOfGaia.MOD_ID);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(GaiaTags.DIMENSIONAL_BOXES).add(GaiaRegistry.BOX_OVERWORLD.key(), GaiaRegistry.BOX_NETHER.key(), GaiaRegistry.BOX_END.key());
		this.tag(GaiaTags.GOLDEN_TOOLS).add(Items.GOLDEN_AXE.builtInRegistryHolder().key(), Items.GOLDEN_SHOVEL.builtInRegistryHolder().key(), Items.GOLDEN_PICKAXE.builtInRegistryHolder().key(), Items.GOLDEN_HOE.builtInRegistryHolder().key(), Items.GOLDEN_SWORD.builtInRegistryHolder().key());
		this.tag(GaiaTags.RECORDS).add(Items.MUSIC_DISC_13.builtInRegistryHolder().key(), Items.MUSIC_DISC_CAT.builtInRegistryHolder().key(), Items.MUSIC_DISC_BLOCKS.builtInRegistryHolder().key(), Items.MUSIC_DISC_CHIRP.builtInRegistryHolder().key(),
				Items.MUSIC_DISC_FAR.builtInRegistryHolder().key(), Items.MUSIC_DISC_MALL.builtInRegistryHolder().key(), Items.MUSIC_DISC_MELLOHI.builtInRegistryHolder().key(), Items.MUSIC_DISC_STAL.builtInRegistryHolder().key(), Items.MUSIC_DISC_STRAD.builtInRegistryHolder().key(),
				Items.MUSIC_DISC_WARD.builtInRegistryHolder().key(), Items.MUSIC_DISC_11.builtInRegistryHolder().key(), Items.MUSIC_DISC_WAIT.builtInRegistryHolder().key(), Items.MUSIC_DISC_OTHERSIDE.builtInRegistryHolder().key(), Items.MUSIC_DISC_PIGSTEP.builtInRegistryHolder().key());

		this.tag(HEAD).add(GaiaRegistry.HEADGEAR_BOOK.key(), GaiaRegistry.HEADGEAR_MOB.key(), GaiaRegistry.HEADGEAR_BOLT.key(),
				GaiaRegistry.HEADGEAR_ARROW.key(), GaiaRegistry.HEADGEAR_DOLL.key(), GaiaRegistry.HEADGEAR_EARS_ELF.key());
		this.tag(BODY).add(GaiaRegistry.SEASHELL_HAIRPIN.key());
		this.tag(HANDS).add(GaiaRegistry.KNUCKLES.key());
		this.tag(NECKLACE).add(GaiaRegistry.HEAVY_BARBELL.key());
		this.tag(RING).add(GaiaRegistry.RING_OF_SPEED.key(), GaiaRegistry.RING_OF_HASTE.key(), GaiaRegistry.RING_OF_JUMP.key(), GaiaRegistry.RING_OF_NIGHT.key());

		this.tag(GaiaTags.NUGGETS_DIAMOND).add(GaiaRegistry.DIAMOND_SHARD.key());
		this.tag(GaiaTags.NUGGETS_EMERALD).add(GaiaRegistry.EMERALD_SHARD.key());
		this.tag(Tags.Items.NUGGETS).addTags(GaiaTags.NUGGETS_DIAMOND, GaiaTags.NUGGETS_EMERALD);

		this.tag(Tags.Items.TOOLS_SHIELD).add(
				GaiaRegistry.BONE_SHIELD.key(), GaiaRegistry.STONE_SHIELD.key(),
				GaiaRegistry.IRON_SHIELD.key(), GaiaRegistry.GOLD_SHIELD.key()
		);
		this.tag(ItemTags.DURABILITY_ENCHANTABLE).add(
				GaiaRegistry.BONE_SHIELD.key(), GaiaRegistry.STONE_SHIELD.key(),
				GaiaRegistry.IRON_SHIELD.key(), GaiaRegistry.GOLD_SHIELD.key()
		);

		this.tag(GaiaTags.BOOK_REPAIR_ITEMS).add(GaiaRegistry.QUILL.key());
		this.tag(GaiaTags.CURSED_METAL_REPAIR_ITEMS).addTag(Tags.BlockItems.OBSIDIANS_NORMAL.item());
	}
}
