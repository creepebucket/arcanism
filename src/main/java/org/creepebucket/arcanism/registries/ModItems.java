package org.creepebucket.arcanism.registries;

import net.minecraft.world.item.BlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import org.creepebucket.arcanism.items.ManaCell;
import org.creepebucket.arcanism.items.Wand;
import org.creepebucket.arcanism.items.WandItemPlaceholder;
import org.creepebucket.arcanism.spells.PackedSpell;
import org.creepebucket.arcanism.utils.registry.RegistryUtils;

import static org.creepebucket.arcanism.utils.registry.RegistryUtils.simpleItemProperties;

public class ModItems {
    // =====普通物品=====
    public static final DeferredItem<WandItemPlaceholder> WAND_ITEM_PLACEHOLDER =
            RegistryUtils.ITEMS.register("wand_item_placeholder", registryName -> new WandItemPlaceholder(simpleItemProperties(registryName).stacksTo(64)));

    public static final DeferredItem<Wand> WAND =
            RegistryUtils.ITEMS.register("rg_alloy_wand", registryName -> new Wand(               simpleItemProperties(registryName).stacksTo(1), 1000, 5));

    public static final DeferredItem<PackedSpell> PACKED_SPELL =
            RegistryUtils.ITEMS.register("packed_spell", registryName -> new PackedSpell(        simpleItemProperties(registryName).stacksTo(64)));

    // =====魔力单元=====
    public static final DeferredItem<ManaCell> MANA_CELL_SIZE_1 =
            RegistryUtils.ITEMS.register("mana_cell_size_1", registryName -> new ManaCell(           simpleItemProperties(registryName).stacksTo(1), 8_000_000.0));

    public static final DeferredItem<ManaCell> MANA_CELL_SIZE_2 =
            RegistryUtils.ITEMS.register("mana_cell_size_2", registryName -> new ManaCell(           simpleItemProperties(registryName).stacksTo(1), 64_000_000.0));

    public static final DeferredItem<ManaCell> MANA_CELL_SIZE_3 =
            RegistryUtils.ITEMS.register("mana_cell_size_3", registryName -> new ManaCell(           simpleItemProperties(registryName).stacksTo(1), 512_000_000.0));

    public static final DeferredItem<ManaCell> MANA_CELL_SIZE_4 =
            RegistryUtils.ITEMS.register("mana_cell_size_4", registryName -> new ManaCell(           simpleItemProperties(registryName).stacksTo(1), 4_096_000_000.0));

    public static final DeferredItem<ManaCell> MANA_CELL_SIZE_5 =
            RegistryUtils.ITEMS.register("mana_cell_size_5", registryName -> new ManaCell(           simpleItemProperties(registryName).stacksTo(1), 32_768_000_000.0));

    // =====方块物品=====
    public static final DeferredItem<BlockItem> BASIC_MAMA_CONNECTOR_BLOCK_ITEM =
            RegistryUtils.ITEMS.registerSimpleBlockItem(ModBlocks.BASIC_MANA_CONNECTOR);

    public static final DeferredItem<BlockItem> HORIZONTAL_MANA_CONNECTOR_BLOCK_ITEM =
            RegistryUtils.ITEMS.registerSimpleBlockItem(ModBlocks.HORIZONTAL_MANA_CONNECTOR);

    public static final DeferredItem<BlockItem> VERTICAL_MANA_CONNECTOR_BLOCK_ITEM =
            RegistryUtils.ITEMS.registerSimpleBlockItem(ModBlocks.VERTICAL_MANA_CONNECTOR);

    public static void register(IEventBus eventBus) {
        RegistryUtils.ITEMS.register(eventBus);
    }
}
