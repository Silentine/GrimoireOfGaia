package gaia.registry;

import gaia.Reference;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootPredicates;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConditionalValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.Maximum;
import net.minecraft.world.level.storage.loot.providers.number.ints.Minimum;
import net.minecraft.world.level.storage.loot.providers.number.ints.Modulus;
import net.minecraft.world.level.storage.loot.providers.number.ints.Quotient;
import net.minecraft.world.level.storage.loot.providers.number.ints.Sum;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;

public class GaiaIntProviders {
	public static final ResourceKey<ContextIntProvider> COOKING_TIME_FIRESHARD = createKey("cooking/fireshard");
	public static final ResourceKey<ContextIntProvider> COOKING_TIME_GIGA_GEAR = createKey("cooking/giga_gear");
	public static final ResourceKey<ContextIntProvider> COOKING_TIME_STONE_COAL = createKey("cooking/stone_coal");
	public static final ResourceKey<ContextIntProvider> COOKING_TIME_SOULFIRE = createKey("cooking/soulfire");

	private static ResourceKey<ContextIntProvider> createKey(String location) {
		return ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Reference.modLoc(location));
	}

	public static void bootstrap(BootstrapContext<ContextIntProvider> context) {
		HolderGetter<LootItemCondition> predicates = context.lookup(Registries.PREDICATE);
		Holder.Reference<ContextIntProvider> normalBurnTime = context.register(ContextIntProviders.COOKING_NORMAL_BURN_TIME_REDUCTION_FACTOR, new ConstantValue(1));
		Holder.Reference<ContextIntProvider> fastBurnTime = context.register(ContextIntProviders.COOKING_FAST_BURN_TIME_REDUCTION_FACTOR, new ConstantValue(2));
		context.register(COOKING_TIME_FIRESHARD, cooking(predicates, normalBurnTime, fastBurnTime, 20000));
		context.register(COOKING_TIME_GIGA_GEAR, cooking(predicates, normalBurnTime, fastBurnTime, 1240000));
		context.register(COOKING_TIME_STONE_COAL, cooking(predicates, normalBurnTime, fastBurnTime, 3600));
		context.register(COOKING_TIME_SOULFIRE, cooking(predicates, normalBurnTime, fastBurnTime, 11600));
	}

	private static ContextIntProvider cooking(
			HolderGetter<LootItemCondition> predicates,
			Holder.Reference<ContextIntProvider> normalBurnTimeDivisor,
			Holder.Reference<ContextIntProvider> fastBurnTimeDivisor,
			int timeSeconds
	) {
		Holder<LootItemCondition> fasterCookingBlocks = predicates.getOrThrow(LootPredicates.FAST_FURNACE);
		ContextIntProvider fastConditional = new ConditionalValue(fasterCookingBlocks, fastBurnTimeDivisor, normalBurnTimeDivisor);
		return div(exactly(timeSeconds), Holder.direct(fastConditional)).value();
	}

	public static Holder<ContextIntProvider> exactly(int value) {
		return Holder.direct(new ConstantValue(value));
	}

	@SafeVarargs
	public static Holder<ContextIntProvider> max(Holder<ContextIntProvider>... inputs) {
		return Holder.direct(new Maximum(HolderSet.direct(inputs)));
	}

	@SafeVarargs
	public static Holder<ContextIntProvider> min(Holder<ContextIntProvider>... inputs) {
		return Holder.direct(new Minimum(HolderSet.direct(inputs)));
	}

	public static Holder<ContextIntProvider> mod(Holder<ContextIntProvider> left, Holder<ContextIntProvider> right) {
		return Holder.direct(new Modulus(left, right));
	}

	public static Holder<ContextIntProvider> div(Holder<ContextIntProvider> left, Holder<ContextIntProvider> right) {
		return Holder.direct(new Quotient(left, right));
	}

	@SafeVarargs
	public static Holder<ContextIntProvider> add(Holder<ContextIntProvider>... inputs) {
		return Holder.direct(new Sum(HolderSet.direct(inputs)));
	}

	public static Holder<ContextIntProvider> between(int min, int max) {
		return Holder.direct(new UniformGenerator(exactly(min), exactly(max)));
	}
}
