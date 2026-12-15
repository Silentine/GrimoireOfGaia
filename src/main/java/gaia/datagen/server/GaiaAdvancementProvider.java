package gaia.datagen.server;

import gaia.GrimoireOfGaia;
import gaia.registry.GaiaRegistry;
import gaia.registry.helper.MobReg;
import gaia.registry.helper.PropReg;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.EnterBlockTrigger;
import net.minecraft.advancements.triggers.KilledTrigger;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GaiaAdvancementProvider {
	public static final Map<EntityType<?>, AdvancementHolder> entityTypeAdvancementMap = new HashMap<>();


	public static class GaiaAdvancementGenerator extends AdvancementSubProvider {
		private final HolderGetter<EntityType<?>> entityTypes;
		private final HolderGetter<Block> blocks;

		public GaiaAdvancementGenerator(BootstrapContext<Advancement> output) {
			super(output);
			this.entityTypes = output.lookup(Registries.ENTITY_TYPE);
			this.blocks = output.lookup(Registries.BLOCK);
		}

		@Override
		public void generate() {
			//Root advancement
			AdvancementHolder root = Advancement.Builder.advancement()
					.display(rootDisplay(GaiaRegistry.DOLL_DRYAD.get(), advancementPrefix("root" + ".title"),
							advancementPrefix("root" + ".desc"), modLoc("textures/block/pearl_block_bottom.png")))
					.addCriterion("join", EnterBlockTrigger.TriggerInstance.entersBlock(this.blocks, Blocks.AIR))
					.save(this.output, rootID("root"));

			//Generate an advancement for every mob in GaiaRegistry
			addKillAdvancement(GaiaRegistry.ANT_SALVAGER, GaiaRegistry.PROJECTILE_POISON.get(), root);
			addKillAdvancement(GaiaRegistry.ANT_WORKER, Items.DYE.green(), root);
			addKillAdvancement(GaiaRegistry.ANUBIS, GaiaRegistry.SKELETON_STAFF.get(), root);
			addKillAdvancement(GaiaRegistry.ARACHNE, GaiaRegistry.CAVE_SPIDER_STAFF.get(), root);
			addKillAdvancement(GaiaRegistry.BANSHEE, GaiaRegistry.SOULFIRE.get(), root);
			addKillAdvancement(GaiaRegistry.BEHENDER, GaiaRegistry.WEAPON_BOOK_ENDER.get(), root);
			addKillAdvancement(GaiaRegistry.BONE_KNIGHT, GaiaRegistry.BONE_SHIELD.get(), root);
			addKillAdvancement(GaiaRegistry.CECAELIA, GaiaRegistry.SHINY_PEARL.get(), root);
			addKillAdvancement(GaiaRegistry.COBBLESTONE_GOLEM, GaiaRegistry.WEAPON_BOOK_METAL.get(), root);
			addKillAdvancement(GaiaRegistry.CREEP, GaiaRegistry.DOLL_CREEPER_GIRL_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.CYAN_FLOWER, GaiaRegistry.MANDRAKE.get(), root);
			addKillAdvancement(GaiaRegistry.DEATHWORD, Items.PAPER, root);
			addKillAdvancement(GaiaRegistry.DULLAHAN, GaiaRegistry.DOLL_DULLAHAN_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.ENDER_EYE, Items.ENDER_PEARL, root);
			addKillAdvancement(GaiaRegistry.FLESH_LICH, GaiaRegistry.ZOMBIE_STAFF.get(), root);
			addKillAdvancement(GaiaRegistry.GELATINOUS_SLIME, GaiaRegistry.DOLL_SLIME_GIRL_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.GOBLIN_FERAL, Items.WOODEN_AXE, root);
			addKillAdvancement(GaiaRegistry.GRAVEMITE, Items.COBBLESTONE, root);
			addKillAdvancement(GaiaRegistry.HARPY, GaiaRegistry.DECO_NEST_HARPY_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.KOBOLD, Items.BOW, root);
			addKillAdvancement(GaiaRegistry.MANDRAGORA, GaiaRegistry.DECO_GARDEN_GNOME_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.MATANGO, Items.RED_MUSHROOM, root);
			addKillAdvancement(GaiaRegistry.MIMIC, Items.CHEST, root);
			addKillAdvancement(GaiaRegistry.MINOTAUR, GaiaRegistry.MINOTAUR_HAMMER.get(), root);
			addKillAdvancement(GaiaRegistry.MINOTAURUS, GaiaRegistry.WEAPON_BOOK_BATTLE.get(), root);
			addKillAdvancement(GaiaRegistry.MUMMY, Items.ROTTEN_FLESH, root);
			addKillAdvancement(GaiaRegistry.NAGA, GaiaRegistry.GOLD_SHIELD.get(), root);
			addKillAdvancement(GaiaRegistry.NINE_TAILS, GaiaRegistry.DOLL_NINE_TAILS_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.ONI, GaiaRegistry.METAL_CLUB.get(), root);
			addKillAdvancement(GaiaRegistry.ORC, Items.STONE_AXE, root);
			addKillAdvancement(GaiaRegistry.SHAMAN, GaiaRegistry.ROTTEN_HEART.get(), root);
			addKillAdvancement(GaiaRegistry.SHARKO, GaiaRegistry.SHINY_PEARL.get(), root);
			addKillAdvancement(GaiaRegistry.SIREN, Items.COD, root);
			addKillAdvancement(GaiaRegistry.SLUDGE_GIRL, Items.SLIME_BALL, root);
			addKillAdvancement(GaiaRegistry.SPHINX, GaiaRegistry.BUST_SPHINX_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.SPORELING, Items.BROWN_MUSHROOM, root);
			addKillAdvancement(GaiaRegistry.SPRIGGAN, Items.OAK_LOG, root);
			addKillAdvancement(GaiaRegistry.SUCCUBUS, GaiaRegistry.FIRESHARD.get(), root);
			addKillAdvancement(GaiaRegistry.TOAD, Items.SLIME_BALL, root);
			addKillAdvancement(GaiaRegistry.VALKYRIE, GaiaRegistry.BUST_VALKYRIE_ITEM.get(), root);
			addKillAdvancement(GaiaRegistry.WERECAT, GaiaRegistry.MEAT.get(), root);
			addKillAdvancement(GaiaRegistry.WITCH, Items.POTION, root);
			addKillAdvancement(GaiaRegistry.WITHER_COW, GaiaRegistry.WITHERED_BRAIN.get(), root);
		}

		/**
		 * Adds an advancement for killing a mob.
		 *
		 * @param mobReg The mob registry object.
		 * @param item   The item to display in the advancement.
		 * @param root   The root advancement.
		 */
		protected void addKillAdvancement(MobReg<? extends LivingEntity> mobReg, @Nullable Item item, AdvancementHolder root) {
			Identifier registryLocation = modLoc(mobReg.getName());
			Item icon = item != null ? item : mobReg.getSpawnEgg().asOptional().orElse(Items.EGG);
			AdvancementHolder advancement = Advancement.Builder.advancement()
					.display(simpleDisplay(icon, registryLocation.getPath()))
					.parent(root)
					.addCriterion("kill", onKill(mobReg.getEntityType()))
					.save(this.output, rootID(registryLocation.getPath()));
			entityTypeAdvancementMap.put(mobReg.getEntityType(), advancement);
		}

		/**
		 * Adds an advancement for killing a prop mob.
		 *
		 * @param propReg The prop mob registry object.
		 * @param item    The item to display in the advancement.
		 * @param root    The root advancement.
		 */
		protected void addKillAdvancement(PropReg<? extends LivingEntity> propReg, @Nullable Item item, AdvancementHolder root) {
			Identifier registryLocation = modLoc(propReg.getName());
			Item icon = item != null ? item : propReg.getSpawnEgg().asOptional().orElse(Items.EGG);
			AdvancementHolder advancement = Advancement.Builder.advancement()
					.display(simpleDisplay(icon, registryLocation.getPath()))
					.parent(root)
					.addCriterion("kill", onKill(propReg.getEntityType()))
					.save(this.output, rootID(registryLocation.getPath()));
			entityTypeAdvancementMap.put(propReg.getEntityType(), advancement);
		}

		/**
		 * Generate a root DisplayInfo object.
		 *
		 * @param icon       The icon to use.
		 * @param titleKey   The title key.
		 * @param descKey    The description key.
		 * @param background The background texture.
		 * @return The DisplayInfo object.
		 */
		protected DisplayInfo rootDisplay(ItemLike icon, String titleKey, String descKey, Identifier background) {
			return new DisplayInfo(new ItemStackTemplate(icon.asItem()),
					Component.translatable(titleKey),
					Component.translatable(descKey),
					Optional.of(new ClientAsset.ResourceTexture(background)), AdvancementType.TASK, false, false, false);
		}

		/**
		 * Generate a simple DisplayInfo object.
		 *
		 * @param icon The icon to use.
		 * @param name The name of the advancement.
		 * @return The DisplayInfo object.
		 */
		protected DisplayInfo simpleDisplay(ItemLike icon, String name) {
			return new DisplayInfo(new ItemStackTemplate(icon.asItem()),
					Component.translatable(advancementPrefix(name + ".title")),
					Component.translatable(advancementPrefix(name + ".desc")),
					Optional.empty(), AdvancementType.TASK, true, false, false);
		}

		/**
		 * Get a trigger instance for killing an entity.
		 *
		 * @param entityType The entity type.
		 * @return The trigger instance.
		 */
		protected Criterion<KilledTrigger.TriggerInstance> onKill(EntityType<?> entityType) {
			return KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(this.entityTypes, entityType));
		}

		/**
		 * Generate a Identifier that has the mod ID as the namespace.
		 *
		 * @param path The path.
		 * @return The Identifier.
		 */
		private Identifier modLoc(String path) {
			return GrimoireOfGaia.modLoc(path);
		}

		/**
		 * Generate an advancement prefix.
		 *
		 * @param name The name of the advancement.
		 * @return The prefix.
		 */
		private String advancementPrefix(String name) {
			return "advancement." + GrimoireOfGaia.MOD_ID + "." + name;
		}

		/**
		 * Generate a root advancement ID.
		 *
		 * @param name The name of the advancement.
		 * @return The advancement ID.
		 */
		private String rootID(String name) {
			return modLoc("main/" + name).toString();
		}
	}
}
