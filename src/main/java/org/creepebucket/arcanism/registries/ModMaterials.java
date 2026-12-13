package org.creepebucket.arcanism.registries;

import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.IEventBus;
import org.creepebucket.arcanism.utils.registry.MaterialKit;

public class ModMaterials {
    // 在这里注册合成材料
    public static final Component ALLOTROPE_TOOLTIP = Component.translatable("tooltip.arcanism.material.allotrope");

    public static final MaterialKit SILVER = MaterialKit.create("silver", null);

    // =====魔导同素体=====
    public static final MaterialKit ALLOTROPE_SILVER = MaterialKit.create("allotrope_silver", ALLOTROPE_TOOLTIP);

    public static final MaterialKit ALLOTROPE_COPPER = MaterialKit.create("allotrope_copper", ALLOTROPE_TOOLTIP);

    public static final MaterialKit ALLOTROPE_GOLD   = MaterialKit.create("allotrope_gold"  , ALLOTROPE_TOOLTIP);

    public static final MaterialKit ALLOTROPE_IRON   = MaterialKit.create("allotrope_iron"  , ALLOTROPE_TOOLTIP);

    public static void register(IEventBus eventBus) {
        // 材料物品在类初始化时已注入 RegistryUtils.ITEMS，本方法只用于在注册事件触发前完成初始化
    }
}
