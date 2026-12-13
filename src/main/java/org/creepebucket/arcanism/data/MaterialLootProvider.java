package org.creepebucket.arcanism.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.creepebucket.arcanism.utils.registry.MaterialRegistry;
import org.creepebucket.arcanism.utils.registry.TagPrefix;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.creepebucket.arcanism.Arcanism.MODID;

/**
 * 材料方块的战利品表：材料块掉落自身，矿石掉落对应的粗材料
 */
public class MaterialLootProvider extends BlockLootSubProvider {

    public MaterialLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        for (var variant : MaterialRegistry.BLOCK_VARIANTS) {
            var block = variant.block().value();
            if (!BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(MODID)) continue;
            if (variant.prefix() == TagPrefix.ore) {
                this.dropOther(block, variant.material().items.get(TagPrefix.raw).value());
            } else {
                this.dropSelf(block);
            }
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        List<Block> knownBlocks = new ArrayList<>();
        for (var variant : MaterialRegistry.BLOCK_VARIANTS) {
            if (BuiltInRegistries.BLOCK.getKey(variant.block().value()).getNamespace().equals(MODID)) knownBlocks.add(variant.block().value());
        }
        return knownBlocks;
    }
}
