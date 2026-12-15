package fuzs.enchantmentinsights.common.client.handler;

import com.google.common.collect.Lists;
import fuzs.enchantmentinsights.common.EnchantmentInsights;
import fuzs.enchantmentinsights.common.client.gui.tooltip.EnchantmentTooltipLines;
import fuzs.enchantmentinsights.common.client.util.EnchantmentWithLevel;
import fuzs.enchantmentinsights.common.config.ClientConfig;
import fuzs.tooltipinsights.common.api.v1.client.handler.TooltipDescriptionsHandler;
import fuzs.tooltipinsights.common.api.v1.config.StyledTooltipsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.inventory.EnchantmentOptionButton;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public final class EnchantingTableTooltipHandler extends TooltipDescriptionsHandler<EnchantmentWithLevel, ClientConfig.EnchantmentTooltipComponents> {
    public static final EnchantingTableTooltipHandler INSTANCE = new EnchantingTableTooltipHandler();

    private EnchantingTableTooltipHandler() {
        super(EnchantmentTooltipLines.ENCHANTMENT_SUPPLIERS);
    }

    public void onEndClientTick(Minecraft minecraft) {
        if (minecraft.gui.screen() instanceof EnchantmentScreen screen) {
            for (int i = 0; i < screen.enchantmentOptions.length; i++) {
                EnchantmentOptionButton button = screen.enchantmentOptions[i];
                Component clue = button.getMessage();
                if (clue == CommonComponents.EMPTY) {
                    continue;
                }

                List<Component> tooltipLines = Lists.newArrayList(clue);
                this.onGatherTooltipComponents(minecraft, tooltipLines);
                if (tooltipLines.size() > 1 || tooltipLines.getFirst() != clue) {
                    button.setTooltip(screen.getTooltip(i, CommonComponents.joinLines(tooltipLines)));
                }
            }
        }
    }

    @Override
    protected StyledTooltipsConfig<ClientConfig.EnchantmentTooltipComponents> getStyleConfig() {
        return EnchantmentInsights.CONFIG.get(ClientConfig.class).enchantingTableTooltips;
    }

    @Override
    protected Map<ComponentContents, EnchantmentWithLevel> getByName(ItemStack itemStack, HolderLookup.Provider registries) {
        Stream<EnchantmentWithLevel> stream = registries.lookupOrThrow(Registries.ENCHANTMENT)
                .listElements()
                .map(EnchantmentWithLevel::new);
        return EnchantedItemTooltipHandler.getByName(stream);
    }
}
