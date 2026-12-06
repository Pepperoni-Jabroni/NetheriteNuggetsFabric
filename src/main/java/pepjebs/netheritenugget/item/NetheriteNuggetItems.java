package pepjebs.netheritenugget.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import pepjebs.netheritenugget.NetheriteNuggetMod;

public class NetheriteNuggetItems {

    private static final ResourceKey<Item> NETHERITE_NUGGET_KEY = ResourceKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath(NetheriteNuggetMod.MODID, "netherite_nugget"));

    public static final NetheriteNuggetItem NETHERITE_NUGGET = new NetheriteNuggetItem(
            new Item.Properties().setId(NETHERITE_NUGGET_KEY).fireResistant());

    // CreativeModeTabs keeps its keys private in 26.3
    private static final ResourceKey<CreativeModeTab> INGREDIENTS_TAB =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("ingredients"));

    public static void onLoad() {
        Registry.register(BuiltInRegistries.ITEM, NETHERITE_NUGGET_KEY, NETHERITE_NUGGET);
        CreativeModeTabEvents.modifyOutputEvent(INGREDIENTS_TAB).register(output ->
                output.insertAfter(Items.NETHERITE_INGOT, NETHERITE_NUGGET));
    }
}
