package org.creepebucket.arcanism.utils.registry;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class MaterialRegistry {

    public static final Map<Identifier, Material> MATERIALS = new LinkedHashMap<>();
    public static final List<ItemVariant> ITEM_VARIANTS = new ArrayList<>();
    public static final List<BlockVariant> BLOCK_VARIANTS = new ArrayList<>();

    public record ItemVariant(Material material, TagPrefix prefix, Holder<Item> item) {}

    public record BlockVariant(Material material, TagPrefix prefix, Holder<Block> block) {}

    public static Material register(Material material) {
        MATERIALS.put(material.id, material);
        return material;
    }

    public static Material get(Identifier id) {
        return MATERIALS.get(id);
    }

    public static Stream<Material> stream() {
        return MATERIALS.values().stream();
    }
}
