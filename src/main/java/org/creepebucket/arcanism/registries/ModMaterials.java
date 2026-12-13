package org.creepebucket.arcanism.registries;

import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.IEventBus;
import org.creepebucket.arcanism.utils.registry.Material;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;
import static org.creepebucket.arcanism.Arcanism.MODID;

public class ModMaterials {
    // 在这里注册合成材料
    public static final Component ALLOTROPE_TOOLTIP = Component.translatable("tooltip.arcanism.material.allotrope");

    // =====常规金属=====
    public static final Material IRON   = new Material.Builder(fromNamespaceAndPath(MODID, "iron"  )).buildAndRegister();

    public static final Material COPPER = new Material.Builder(fromNamespaceAndPath(MODID, "copper")).buildAndRegister();

    public static final Material GOLD   = new Material.Builder(fromNamespaceAndPath(MODID, "gold"  )).buildAndRegister();

    public static final Material SILVER = new Material.Builder(fromNamespaceAndPath(MODID, "silver")).buildAndRegister();

    // =====魔导同素体=====
    public static final Material ALLOTROPE_SILVER = new Material.Builder(fromNamespaceAndPath(MODID, "allotrope_silver")).tooltip(ALLOTROPE_TOOLTIP).buildAndRegister();

    public static final Material ALLOTROPE_COPPER = new Material.Builder(fromNamespaceAndPath(MODID, "allotrope_copper")).tooltip(ALLOTROPE_TOOLTIP).buildAndRegister();

    public static final Material ALLOTROPE_GOLD   = new Material.Builder(fromNamespaceAndPath(MODID, "allotrope_gold"  )).tooltip(ALLOTROPE_TOOLTIP).buildAndRegister();

    public static final Material ALLOTROPE_IRON   = new Material.Builder(fromNamespaceAndPath(MODID, "allotrope_iron"  )).tooltip(ALLOTROPE_TOOLTIP).buildAndRegister();

    public static void register(IEventBus eventBus) {
        // 材料物品在类初始化时已注入 RegistryUtils.ITEMS，本方法只用于在注册事件触发前完成初始化
    }
}
