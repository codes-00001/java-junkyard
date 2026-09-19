package name.minecraft_plus_plus.item;

import name.minecraft_plus_plus.entity.ModEntityTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

import java.util.function.Function;

public class ModItems
{
    public static final Item TEST_CREEPER_SPAWN_EGG = register(ModItemIds.TEST_CREEPER_SPAWN_EGG, SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntityTypes.TEST_CREEPER));

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings)
    {
        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void intialize()
    {

    }
}