package org.creepebucket.arcanism.registries;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.creepebucket.arcanism.data.GeneralItemModelProvider;
import org.creepebucket.arcanism.items.api.ModItemExtensions;

import java.util.List;

import static org.creepebucket.arcanism.Arcanism.MODID;
import static org.creepebucket.arcanism.registries.ModItems.stackTo;

public class ModMaterialItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    // 在这里注册合成材料
    public static final Component ALLOTROPE_TOOLTIP = Component.translatable("tooltip.arcanism.material.allotrope");

    public static final DeferredItem<MaterialItem> SILVER_INGOT = material("silver_ingot", null);

    // =====魔导同素体=====
    public static final DeferredItem<MaterialItem> ISOTOPE_SILVER_INGOT = material("isotope_silver_ingot", ALLOTROPE_TOOLTIP);

    public static final DeferredItem<MaterialItem> ISOTOPE_COPPER_INGOT = material("isotope_copper_ingot", ALLOTROPE_TOOLTIP);

    public static final DeferredItem<MaterialItem> ISOTOPE_GOLD_INGOT = material("isotope_gold_ingot", ALLOTROPE_TOOLTIP);

    public static final DeferredItem<MaterialItem> ISOTOPE_IRON_INGOT = material("isotope_iron_ingot", ALLOTROPE_TOOLTIP);

    public static DeferredItem<MaterialItem> material(String name, Component tooltip) {
        var item = ITEMS.register(name, registryName -> new MaterialItem(stackTo(64, registryName), tooltip));
        GeneralItemModelProvider.MODEL_ITEMS.add(item);
        return item;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static class MaterialItem extends Item implements ModItemExtensions {

        public Component tooltip;

        public MaterialItem(Properties properties, Component tooltip) {
            super(properties);
            this.tooltip = tooltip;
        }

        @Override
        public void appendTooltip(ItemStack stack, List<Component> lines, boolean ctrl, boolean shift, boolean alt) {
            if (tooltip != null) lines.add(tooltip.copy().withStyle(ChatFormatting.GRAY));
        }
    }
}
