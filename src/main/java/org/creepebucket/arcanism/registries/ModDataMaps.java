package org.creepebucket.arcanism.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;
import org.creepebucket.arcanism.data.materials.MaterialStats;

import static org.creepebucket.arcanism.Arcanism.MODID;

public class ModDataMaps {

    public static final DataMapType<Item, MaterialStats> MATERIAL_STATS = DataMapType.builder(
            Identifier.fromNamespaceAndPath(MODID, "material_stats"),
            Registries.ITEM,
            MaterialStats.CODEC
    ).synced(MaterialStats.CODEC, false).build();

    public static void register(RegisterDataMapTypesEvent event) {
        event.register(MATERIAL_STATS);
    }
}
