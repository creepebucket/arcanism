package org.creepebucket.arcanism.utils.registry;

import java.util.Set;

public class MaterialFlag {

    public static final MaterialFlag GENERATE_INGOT = new MaterialFlag("generate_ingot");
    public static final MaterialFlag GENERATE_NUGGET = new MaterialFlag("generate_nugget");
    public static final MaterialFlag GENERATE_BLOCK = new MaterialFlag("generate_block");
    public static final MaterialFlag GENERATE_ORE = new MaterialFlag("generate_ore");
    public static final MaterialFlag GENERATE_RAW = new MaterialFlag("generate_raw");
    public static final MaterialFlag GENERATE_DUST = new MaterialFlag("generate_dust");
    public static final MaterialFlag GENERATE_PLATE = new MaterialFlag("generate_plate");

    public static final Set<MaterialFlag> DEFAULT_FLAGS = Set.of(
            GENERATE_INGOT, GENERATE_NUGGET, GENERATE_BLOCK, GENERATE_ORE, GENERATE_RAW, GENERATE_DUST, GENERATE_PLATE);

    public String name;

    public MaterialFlag(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
