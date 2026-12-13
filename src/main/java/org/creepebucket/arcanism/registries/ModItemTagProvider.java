package org.creepebucket.arcanism.registries;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredItem;
import org.creepebucket.arcanism.utils.registry.MaterialRegistry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;
import static org.creepebucket.arcanism.Arcanism.MODID;

public class ModItemTagProvider extends ItemTagsProvider {
    public static Map<TagKey<Item>, List<DeferredItem<? extends Item>>> taggingQueue = new HashMap<>();

    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MODID);
    }

    // 兼容 NeoForge 的 createBlockAndItemTags：提供带 Block 标签 Provider 的重载构造
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, TagsProvider<Block> blockTagsProvider) {
        this(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        boolean hasAdjust = false, hasControl = false, hasCompute = false;

        // 始终创建基础法术标签（即使为空），避免被上层引用时缺失
        this.tag(ModTagKeys.SPELL_BASE_EFFECT);

        // 自动为法术添加标签并记录是否存在对应类别
        for (var entry : SpellRegistry.getRegisteredSpells().entrySet()) {
            var itemSupplier = entry.getKey();
            var logicSupplier = entry.getValue();
            var logic = logicSupplier.get();
        }

        // 若存在对应分类，则确保这些分类标签被创建（即使没有实际条目）
        if (hasAdjust) this.tag(ModTagKeys.SPELL_ADJUST_MOD);
        if (hasCompute) this.tag(ModTagKeys.SPELL_COMPUTE_MOD);
        if (hasControl) this.tag(ModTagKeys.SPELL_CONTROL_MOD);

        var spellModTag = this.tag(ModTagKeys.SPELL_MOD);
        if (hasAdjust) spellModTag.addTag(ModTagKeys.SPELL_ADJUST_MOD);
        if (hasCompute) spellModTag.addTag(ModTagKeys.SPELL_COMPUTE_MOD);
        if (hasControl) spellModTag.addTag(ModTagKeys.SPELL_CONTROL_MOD);

        var spellRoot = this.tag(ModTagKeys.SPELL)
                .addTag(ModTagKeys.SPELL_BASE_EFFECT);
        if (hasAdjust || hasCompute || hasControl) {
            spellRoot.addTag(ModTagKeys.SPELL_MOD);
        }

        // 添加队列中的标签
        for (var i : taggingQueue.entrySet()) this.tag(i.getKey()).add(i.getValue().stream().map(DeferredItem::get).toArray(Item[]::new));

        // 材料变种：把约定 c 标签并入 arcanism 材料标签
        for (var variant : MaterialRegistry.ITEM_VARIANTS) {
            var material = variant.material();
            var prefix = variant.prefix();
            var typeTag = this.tag(prefix.tag(material));
            var conventionalTag = prefix.conventionalTag(material);
            typeTag.addOptionalTag(conventionalTag);
            if (BuiltInRegistries.ITEM.getKey(variant.item().value()).getNamespace().equals(MODID)) {
                typeTag.add(variant.item().value());
                this.tag(prefix.parentTag()).add(variant.item().value());
                this.tag(conventionalTag).add(variant.item().value());
            }
            this.tag(material.itemTag).addTag(prefix.tag(material));
        }

        // 原版物品的材质绑定
        this.tag(ModTagKeys.MATERIAL_WATER).add(Items.WATER_BUCKET, Items.POTION);
        this.tag(ModTagKeys.MATERIAL_ANCIENT_DEBRIS).add(Items.ANCIENT_DEBRIS);
        this.tag(ModTagKeys.MATERIAL_DIAMOND).add(Items.DIAMOND).addOptionalTag(ItemTags.create(fromNamespaceAndPath("c", "gems/diamond")));
    }
}
