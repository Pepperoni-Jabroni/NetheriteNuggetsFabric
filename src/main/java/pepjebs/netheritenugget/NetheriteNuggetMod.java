package pepjebs.netheritenugget;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pepjebs.netheritenugget.config.NetheriteNuggetConfig;
import pepjebs.netheritenugget.item.NetheriteNuggetItems;

/*
 * Netherite tools/armor repair with nuggets via the item tags
 * data/minecraft/tags/item/{repairs_netherite_armor,netherite_tool_materials}.json
 */
public class NetheriteNuggetMod implements ModInitializer {

    public static final String MODID = "netherite_nugget";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @Override
    public void onInitialize(){
        NetheriteNuggetItems.onLoad();
        AutoConfig.register(NetheriteNuggetConfig.class, JanksonConfigSerializer::new);

        NetheriteNuggetConfig conf = AutoConfig.getConfigHolder(NetheriteNuggetConfig.class).getConfig();
        if (conf.piglinBruteNetheriteNuggetDropChance > 1.0F) conf.piglinBruteNetheriteNuggetDropChance = 1.0F;
        if (conf.piglinBruteNetheriteNuggetDropChance < 0.0F) conf.piglinBruteNetheriteNuggetDropChance = 0.0F;
        if (conf.piglinBruteNetheriteNuggetDropChance > 0) {
            var bruteLootTable = EntityTypes.PIGLIN_BRUTE.getDefaultLootTable();
            LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                if (bruteLootTable.isPresent() && key.equals(bruteLootTable.get())) {
                    // 1 roll that succeeds with the configured chance
                    Holder<ContextIntProvider> rolls = Holder.direct(new BinomialDistributionGenerator(
                            Holder.direct(new ConstantValue(1)),
                            Holder.direct(new net.minecraft.world.level.storage.loot.providers.number.floats.ConstantValue(
                                    conf.piglinBruteNetheriteNuggetDropChance))));
                    tableBuilder.withPool(LootPool.lootPool()
                            .setRolls(rolls)
                            .add(LootItem.lootTableItem(NetheriteNuggetItems.NETHERITE_NUGGET)));
                }
            });
        }
    }
}
