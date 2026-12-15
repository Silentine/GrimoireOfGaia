package gaia.item.fuel;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

import java.util.Optional;
import java.util.function.Consumer;

public class FuelItem extends Item {
	public FuelItem(Properties properties) {
		super(properties);
	}

	@Override
	public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
		if (context.level() == null) return;
		LootContext lootContext = this.getLootContext(context.level(), itemStack);
		int burnTime = ResolvableInt.getFromItem(itemStack, DataComponents.COOKING_FUEL, CookingFuel::burnTime,
				lootContext, 0);

		builder.accept(Component.translatable("text.grimoireofgaia.fuel_for_seconds",
				burnTime / 20).withStyle(ChatFormatting.GRAY));
	}

	protected LootContext getLootContext(Level level, ItemStack queriedStack) {
		if (!(level instanceof ServerLevel serverLevel)) {
			return null;
		}
		return new LootContext.Builder(
				new LootParams.Builder(serverLevel)
						.withOptionalParameter(net.neoforged.neoforge.common.loot.NeoForgeLootContextParams.QUERIED_STACK, queriedStack.isEmpty() ? null : queriedStack)
						.create(LootContextParamSets.CONTAINER_PROCESS)
		)
				.create(Optional.empty());
	}
}
