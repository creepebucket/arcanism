package org.creepebucket.arcanism.utils.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.creepebucket.arcanism.registries.ModBlocks;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.UnaryOperator;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;
import static org.creepebucket.arcanism.Arcanism.MODID;
import static org.creepebucket.arcanism.utils.registry.RegistryUtils.registerSimpleItem;

/**
 * 材料形态前缀，决定材料的物品/方块命名、约定标签与生成条件
 */
public class TagPrefix {

    public static final Map<String, TagPrefix> PREFIXES = new LinkedHashMap<>();

    public static final TagPrefix ingot = new TagPrefix("ingot", "ingots", "%s_ingot", null, MaterialFlag.GENERATE_INGOT);

    public static final TagPrefix nugget = new TagPrefix("nugget", "nuggets", "%s_nugget", null, MaterialFlag.GENERATE_NUGGET);

    public static final TagPrefix block = new TagPrefix("block", "storage_blocks", "%s_block",
            properties -> properties.strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL),
            MaterialFlag.GENERATE_BLOCK);

    public static final TagPrefix ore = new TagPrefix("ore", "ores", "%s_ore",
            properties -> properties.strength(3.0F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE),
            MaterialFlag.GENERATE_ORE);

    public static final TagPrefix raw = new TagPrefix("raw", "raw_materials", "raw_%s", null, MaterialFlag.GENERATE_RAW);

    public static final TagPrefix dust = new TagPrefix("dust", "dusts", "%s_dust", null, MaterialFlag.GENERATE_DUST);

    public static final TagPrefix plate = new TagPrefix("plate", "plates", "%s_plate", null, MaterialFlag.GENERATE_PLATE);

    public String name;
    public String convention;
    public String vanillaPattern;
    public UnaryOperator<BlockBehaviour.Properties> blockProperties;
    public MaterialFlag flag;

    public TagPrefix(String name, String convention, String vanillaPattern, UnaryOperator<BlockBehaviour.Properties> blockProperties, MaterialFlag flag) {
        this.name = name;
        this.convention = convention;
        this.vanillaPattern = vanillaPattern;
        this.blockProperties = blockProperties;
        this.flag = flag;
        PREFIXES.put(name, this);
    }

    public boolean isBlock() {
        return blockProperties != null;
    }

    public TagKey<Item> tag(Material material) {
        return ItemTags.create(fromNamespaceAndPath(MODID, "material/" + material.name() + "/" + name));
    }

    public TagKey<Item> conventionalTag(Material material) {
        return ItemTags.create(fromNamespaceAndPath("c", convention + "/" + material.name()));
    }

    public TagKey<Item> parentTag() {
        return ItemTags.create(fromNamespaceAndPath("c", convention));
    }

    public TagKey<Block> blockTag(Material material) {
        return BlockTags.create(fromNamespaceAndPath(MODID, "material/" + material.name() + "/" + name));
    }

    public TagKey<Block> conventionalBlockTag(Material material) {
        return BlockTags.create(fromNamespaceAndPath("c", convention + "/" + material.name()));
    }

    public TagKey<Block> parentBlockTag() {
        return BlockTags.create(fromNamespaceAndPath("c", convention));
    }

    public void registerItem(Material material) {
        var vanillaId = Identifier.withDefaultNamespace(vanillaPattern.formatted(material.name()));
        if (BuiltInRegistries.ITEM.containsKey(vanillaId)) {
            var item = BuiltInRegistries.ITEM.wrapAsHolder(BuiltInRegistries.ITEM.getValue(vanillaId));
            material.items.put(this, item);
            MaterialRegistry.ITEM_VARIANTS.add(new MaterialRegistry.ItemVariant(material, this, item));
            return;
        }
        var item = registerSimpleItem(material.name() + "_" + name, material.tooltip);
        material.items.put(this, item);
        MaterialRegistry.ITEM_VARIANTS.add(new MaterialRegistry.ItemVariant(material, this, item));
    }

    public void registerBlock(Material material) {
        var vanillaId = Identifier.withDefaultNamespace(vanillaPattern.formatted(material.name()));
        if (BuiltInRegistries.BLOCK.containsKey(vanillaId)) {
            var block = BuiltInRegistries.BLOCK.wrapAsHolder(BuiltInRegistries.BLOCK.getValue(vanillaId));
            var item = BuiltInRegistries.ITEM.wrapAsHolder(BuiltInRegistries.ITEM.getValue(vanillaId));
            material.blocks.put(this, block);
            material.items.put(this, item);
            MaterialRegistry.BLOCK_VARIANTS.add(new MaterialRegistry.BlockVariant(material, this, block));
            MaterialRegistry.ITEM_VARIANTS.add(new MaterialRegistry.ItemVariant(material, this, item));
            return;
        }
        var block = ModBlocks.BLOCKS.registerBlock(material.name() + "_" + name, Block::new, blockProperties);
        var item = RegistryUtils.ITEMS.registerSimpleBlockItem(block);
        material.blocks.put(this, block);
        material.items.put(this, item);
        MaterialRegistry.BLOCK_VARIANTS.add(new MaterialRegistry.BlockVariant(material, this, block));
        MaterialRegistry.ITEM_VARIANTS.add(new MaterialRegistry.ItemVariant(material, this, item));
    }
}
