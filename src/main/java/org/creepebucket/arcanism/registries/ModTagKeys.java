package org.creepebucket.arcanism.registries;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static org.creepebucket.arcanism.Arcanism.MODID;

public class ModTagKeys {
    public static final TagKey<Item> SPELL_BASE_EFFECT = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell/base"));
    public static final TagKey<Item> SPELL_ADJUST_MOD = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell/modifier/adjust"));
    public static final TagKey<Item> SPELL_CONTROL_MOD = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell/modifier/control"));
    public static final TagKey<Item> SPELL_COMPUTE_MOD = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell/modifier/compute"));

    public static final TagKey<Item> SPELL = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell"));
    public static final TagKey<Item> SPELL_MOD = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "spell/modifier"));

    // 材质标签：数据表按材质注册，同材质物品自动继承属性
    public static final TagKey<Item> MATERIAL_IRON = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/iron"));
    public static final TagKey<Item> MATERIAL_COPPER = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/copper"));
    public static final TagKey<Item> MATERIAL_GOLD = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/gold"));
    public static final TagKey<Item> MATERIAL_WATER = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/water"));
    public static final TagKey<Item> MATERIAL_ANCIENT_DEBRIS = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/ancient_debris"));
    public static final TagKey<Item> MATERIAL_DIAMOND = ItemTags.create(Identifier.fromNamespaceAndPath(MODID, "material/diamond"));
}
