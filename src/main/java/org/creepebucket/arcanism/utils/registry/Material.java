package org.creepebucket.arcanism.utils.registry;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.*;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;
import static org.creepebucket.arcanism.Arcanism.MODID;

public class Material {

    public Identifier id;
    public Component tooltip;
    public Set<MaterialFlag> flags = new HashSet<>(MaterialFlag.DEFAULT_FLAGS);
    public TagKey<Item> itemTag;
    public Map<TagPrefix, Holder<Item>> items = new LinkedHashMap<>();
    public Map<TagPrefix, Holder<Block>> blocks = new LinkedHashMap<>();

    public Material(Identifier id) {
        this.id = id;
        this.itemTag = ItemTags.create(fromNamespaceAndPath(MODID, "material/" + name()));
    }

    public String name() {
        return id.getPath();
    }

    public boolean hasFlag(MaterialFlag flag) {
        return flags.contains(flag);
    }

    public static class Builder {

        public final Material material;
        public final Set<TagPrefix> ignoredPrefixes = new HashSet<>();

        public Builder(Identifier id) {
            this.material = new Material(id);
        }

        public Builder tooltip(Component tooltip) {
            material.tooltip = tooltip;
            return this;
        }

        public Builder flags(MaterialFlag... flags) {
            material.flags.clear();
            material.flags.addAll(Arrays.asList(flags));
            return this;
        }

        public Builder ignoredTagPrefixes(TagPrefix... prefixes) {
            ignoredPrefixes.addAll(Arrays.asList(prefixes));
            return this;
        }

        public Material buildAndRegister() {
            MaterialRegistry.register(material);
            for (TagPrefix prefix : TagPrefix.PREFIXES.values()) {
                if (!material.hasFlag(prefix.flag) || ignoredPrefixes.contains(prefix)) continue;
                if (prefix.isBlock()) prefix.registerBlock(material);
                else prefix.registerItem(material);
            }
            return material;
        }
    }
}
