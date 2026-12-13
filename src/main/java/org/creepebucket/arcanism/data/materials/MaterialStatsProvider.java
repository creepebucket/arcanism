package org.creepebucket.arcanism.data.materials;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import org.creepebucket.arcanism.registries.ModDataMaps;
import org.creepebucket.arcanism.registries.ModMaterials;
import org.creepebucket.arcanism.registries.ModTagKeys;
import org.creepebucket.arcanism.utils.Mana;

import java.util.concurrent.CompletableFuture;

public class MaterialStatsProvider extends DataMapProvider {

    public MaterialStatsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(ModDataMaps.MATERIAL_STATS)
                // =====常规金属=====
                .add(ModTagKeys.MATERIAL_IRON, new MaterialStats(1, new Mana(6.0e8, 8.0e8, 7.0e8, 9.0e8), new Mana(320.0, 280.0, 300.0, 260.0)), false)
                .add(ModTagKeys.MATERIAL_COPPER, new MaterialStats(1, new Mana(9.0e8, 9.0e8, 6.0e8, 6.0e8), new Mana(240.0, 240.0, 380.0, 380.0)), false)
                .add(ModTagKeys.MATERIAL_GOLD, new MaterialStats(2, new Mana(6.0e8, 5.0e8, 1.0e9, 5.0e8), new Mana(380.0, 420.0, 210.0, 450.0)), false)
                .add(ModMaterials.SILVER.TYPE_TAG, new MaterialStats(2, new Mana(1.0e9, 6.0e8, 6.0e8, 5.0e8), new Mana(210.0, 400.0, 400.0, 450.0)), false)
                // =====魔导同素体=====
                .add(ModMaterials.ALLOTROPE_SILVER.TYPE_TAG, new MaterialStats(3, new Mana(1.6e9, 3.0e8, 2.0e8, 2.0e8), new Mana(90.0, 480.0, 500.0, 520.0)), false)
                .add(ModMaterials.ALLOTROPE_COPPER.TYPE_TAG, new MaterialStats(3, new Mana(3.0e8, 1.55e9, 3.0e8, 2.0e8), new Mana(460.0, 100.0, 490.0, 510.0)), false)
                .add(ModMaterials.ALLOTROPE_GOLD.TYPE_TAG, new MaterialStats(3, new Mana(2.0e8, 3.0e8, 1.55e9, 3.0e8), new Mana(500.0, 470.0, 105.0, 500.0)), false)
                .add(ModMaterials.ALLOTROPE_IRON.TYPE_TAG, new MaterialStats(3, new Mana(3.0e8, 2.0e8, 3.0e8, 1.6e9), new Mana(480.0, 490.0, 480.0, 95.0)), false)
                // =====绝缘材料=====
                .add(ModTagKeys.MATERIAL_WATER, new MaterialStats(1, new Mana(4.0e6, 3.0e7, 1.4e7, 2.0e7), new Mana(125.0, 16.667, 35.714, 25.0)), false)
                .add(ModTagKeys.MATERIAL_ANCIENT_DEBRIS, new MaterialStats(3, new Mana(2.0e6, 2.0e6, 2.0e6, 2.0e6), new Mana(250.0, 250.0, 250.0, 250.0)), false)
                .add(ModTagKeys.MATERIAL_DIAMOND, new MaterialStats(3, new Mana(400.0, 400.0, 400.0, 400.0), new Mana(0.10, 0.10, 0.10, 0.10)), false);
    }
}
