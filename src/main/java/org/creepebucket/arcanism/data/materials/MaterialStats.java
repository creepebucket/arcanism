package org.creepebucket.arcanism.data.materials;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.creepebucket.arcanism.utils.Mana;

public record MaterialStats(int tier, Mana manaCapacity, Mana manaConductivity) {

    public static final Codec<MaterialStats> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("tier").forGetter(MaterialStats::tier),
                    Mana.CODEC.fieldOf("mana_capacity").forGetter(MaterialStats::manaCapacity),
                    Mana.CODEC.fieldOf("mana_conductivity").forGetter(MaterialStats::manaConductivity)
            ).apply(instance, MaterialStats::new)
    );
}
