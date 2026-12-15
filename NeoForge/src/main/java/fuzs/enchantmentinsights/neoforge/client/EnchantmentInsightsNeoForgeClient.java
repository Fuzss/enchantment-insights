package fuzs.enchantmentinsights.neoforge.client;

import fuzs.enchantmentinsights.common.EnchantmentInsights;
import fuzs.enchantmentinsights.common.client.EnchantmentInsightsClient;
import fuzs.enchantmentinsights.common.data.client.ModLanguageProvider;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.neoforge.api.data.v3.core.DataProviderBuilder;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = EnchantmentInsights.MOD_ID, dist = Dist.CLIENT)
public class EnchantmentInsightsNeoForgeClient {

    public EnchantmentInsightsNeoForgeClient() {
        ClientModConstructor.construct(EnchantmentInsights.MOD_ID, EnchantmentInsightsClient::new);
        DataProviderBuilder.of(EnchantmentInsights.MOD_ID).addProvider(ModLanguageProvider::new);
    }
}
