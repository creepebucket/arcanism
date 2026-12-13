package org.creepebucket.arcanism.registries;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.creepebucket.arcanism.utils.registry.MaterialRegistry;

import java.util.concurrent.CompletableFuture;

import static org.creepebucket.arcanism.Arcanism.MODID;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (var variant : MaterialRegistry.BLOCK_VARIANTS) {
            var prefix = variant.prefix();
            var typeTag = this.tag(prefix.blockTag(variant.material()));
            var conventionalTag = prefix.conventionalBlockTag(variant.material());
            typeTag.addOptionalTag(conventionalTag);
            if (BuiltInRegistries.BLOCK.getKey(variant.block().value()).getNamespace().equals(MODID)) {
                typeTag.add(variant.block().value());
                this.tag(prefix.parentBlockTag()).add(variant.block().value());
                this.tag(conventionalTag).add(variant.block().value());
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(variant.block().value());
                this.tag(BlockTags.NEEDS_IRON_TOOL).add(variant.block().value());
            }
        }
    }
}
