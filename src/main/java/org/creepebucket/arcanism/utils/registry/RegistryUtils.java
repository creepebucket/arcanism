package org.creepebucket.arcanism.utils.registry;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.creepebucket.arcanism.data.GeneralItemModelProvider;
import org.creepebucket.arcanism.items.api.ModItemExtensions;

import java.util.List;
import java.util.function.Function;

import static org.creepebucket.arcanism.Arcanism.MODID;

public class RegistryUtils {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static Item.Properties simpleItemProperties(Identifier registryName) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName));
    }

    public static DeferredItem<SimpleItem> registerSimpleItem(String name, Component tooltip) {
        return registerSimpleItem(name, tooltip, registryName -> simpleItemProperties(registryName).stacksTo(64));
    }

    public static DeferredItem<SimpleItem> registerSimpleItem(String name, Component tooltip, Function<Identifier, Item.Properties> properties) {
        var item = ITEMS.register(name, registryName -> new SimpleItem(properties.apply(registryName), tooltip));
        GeneralItemModelProvider.MODEL_ITEMS.add(item);
        return item;
    }

    public static class SimpleItem extends Item implements ModItemExtensions {

        public Component tooltip;

        public SimpleItem(Properties properties, Component tooltip) {
            super(properties);
            this.tooltip = tooltip;
        }

        @Override
        public void appendTooltip(ItemStack stack, List<Component> lines, boolean ctrl, boolean shift, boolean alt) {
            if (tooltip != null) lines.add(tooltip.copy().withStyle(ChatFormatting.GRAY));
        }
    }
}
