package org.creepebucket.arcanism.utils.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;
import static org.creepebucket.arcanism.Arcanism.MODID;
import static org.creepebucket.arcanism.registries.ModItemTagProvider.taggingQueue;
import static org.creepebucket.arcanism.utils.registry.RegistryUtils.registerSimpleItem;

public class MaterialKit {
    public enum MaterialType {
        INGOT("ingot", "ingots");

        public String name;
        public String convention;

        MaterialType(String name, String convention) {
            this.name = name;
            this.convention = convention;
        }
    }

    public DeferredItem<? extends Item> INGOT;
    public TagKey<Item> TYPE_TAG;
    public String name;

    public Map<MaterialType, DeferredItem<? extends Item>> registrations = new HashMap<>();

    public MaterialKit(String name) {
        this.name = name;
    }

    public MaterialKit assign(MaterialType type, DeferredItem<? extends Item> registration) {
        registrations.put(type, registration);
        return this;
    }

    public static MaterialKit create(String name, Component tooltip) {
        return create(name, tooltip, MaterialType.values());
    }

    public static MaterialKit create(String name, Component tooltip, MaterialType[] typesToGenerate) {
        var kit = new MaterialKit(name);

        for (MaterialType type : typesToGenerate) {
            kit.assign(type, registerSimpleItem(name + "_" + type.name, tooltip));
            var item = kit.registrations.get(type);

            taggingQueue.computeIfAbsent(ItemTags.create(fromNamespaceAndPath(MODID, "material/" + name)), k -> new ArrayList<>()).add(item);
            taggingQueue.computeIfAbsent(ItemTags.create(fromNamespaceAndPath(MODID, "material/" + name + "/" + type.name)), k -> new ArrayList<>()).add(item);
            taggingQueue.computeIfAbsent(ItemTags.create(fromNamespaceAndPath("c", type.convention)), k -> new ArrayList<>()).add(item);
            taggingQueue.computeIfAbsent(ItemTags.create(fromNamespaceAndPath("c", type.convention + "/" + name)), k -> new ArrayList<>()).add(item);
        }

        // 初始化常量
        kit.INGOT = kit.registrations.getOrDefault(MaterialType.INGOT, null);

        kit.TYPE_TAG = ItemTags.create(fromNamespaceAndPath(MODID, "material/" + name));

        return kit;
    }

    public TagKey<Item> tag(MaterialType type) {
        return ItemTags.create(fromNamespaceAndPath(MODID, "material/" + name + "/" + type.name));
    }
}
