package org.creepebucket.arcanism;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ModConfig {
	public static final ModConfig CONFIG;
	public static final ModConfigSpec CONFIG_SPEC;

	public final ModConfigSpec.DoubleValue fuelValueMultiplier;
	public final ModConfigSpec.BooleanValue moreBalancedFuel;
	public final ModConfigSpec.BooleanValue disableAnimations;
	public final ModConfigSpec.BooleanValue alwaysShowTooltip;
	public final ModConfigSpec.DoubleValue castMass;
	public final ModConfigSpec.DoubleValue breakEnergyPerHardness;
	public final ModConfigSpec.DoubleValue globalCastCostMult;
	public final ModConfigSpec.BooleanValue clientSideInterpolation;
	public final ModConfigSpec.IntValue clientInterpolationWindow;
	public final ModConfigSpec.IntValue serverDataSyncInterval;
	public final ModConfigSpec.EnumValue<ManaNetSplitMode> manaNetSplitMode;

	static {
		Pair<ModConfig, ModConfigSpec> pair = new ModConfigSpec.Builder()
				.configure(ModConfig::new);
		CONFIG = pair.getLeft();
		CONFIG_SPEC = pair.getRight();
	}

	public ModConfig(ModConfigSpec.Builder builder) {
		/*
		builder.push("examples");

		exampleString = builder
				.comment("A string value example")
				.translation("arcanism.config.example_string")
				.define("example_string", "default_value");

		exampleBoolean = builder
				.comment("A boolean value example")
				.translation("arcanism.config.example_boolean")
				.define("example_boolean", true);

		exampleInt = builder
				.comment("An integer value example, range 0-1000")
				.translation("arcanism.config.example_int")
				.defineInRange("example_int", 100, 0, 1000);

		exampleLong = builder
				.comment("A long value example, range 0-100000")
				.translation("arcanism.config.example_long")
				.defineInRange("example_long", 5000L, 0L, 100000L);

		exampleDouble = builder
				.comment("A double value example, range 0.0-10.0")
				.translation("arcanism.config.example_double")
				.defineInRange("example_double", 1.0, 0.0, 10.0);

		exampleList = builder
				.comment("A list value example")
				.translation("arcanism.config.example_list")
				.defineList("example_list", List.of("a", "b", "c"), () -> "new_entry", (obj) -> true);

		exampleEnum = builder
				.comment("An enum value example")
				.translation("arcanism.config.example_enum")
				.defineEnum("example_enum", ExampleEnum.OPTION_A);

		exampleWhitelist = builder
				.comment("A whitelisted string value example")
				.translation("arcanism.config.example_whitelist")
				.defineInList("example_whitelist", "option_1", Arrays.asList("option_1", "option_2", "option_3"));

		builder.pop(); */

		builder.push("gameplay");

		fuelValueMultiplier = builder.comment("每刻燃烧时间对应的燃料燃值")
				.translation("arcanism.config.fuel_value_multplier")
				.defineInRange("fuel_value_multplier", 8e6, 0.0, Double.MAX_VALUE);

		moreBalancedFuel = builder.comment("使燃料热值更贴近现实")
				.translation("arcanism.config.more_balanced_fuel")
				.define("more_balanced_fuel", false);

		castMass = builder.comment("法术消耗计算使用的固定质量(kg)")
				.translation("arcanism.config.cast_mass")
				.defineInRange("cast_mass", 70.0, 0.0, Double.MAX_VALUE);

		breakEnergyPerHardness = builder.comment("每点方块硬度对应的破坏魔力消耗(J)")
				.translation("arcanism.config.break_energy_per_hardness")
				.defineInRange("break_energy_per_hardness", 1e6, 0.0, Double.MAX_VALUE);

		globalCastCostMult = builder.comment("所有法术魔力消耗的全局乘数")
				.translation("arcanism.config.global_cast_cost_mult")
				.defineInRange("global_cast_cost_mult", 1.0, 0.0, Double.MAX_VALUE);

		manaNetSplitMode = builder.comment("魔力网络因拓扑改变而分割时, 网络中已有魔力的分配方式",
						"half: 两半平分",
						"node_ratio: 按两半的节点数量比例分配",
						"ratio: 按两半的缓冲容量比例分配",
						"largest: 全部分给节点数量较多的一半")
				.translation("arcanism.config.mana_net_split_mode")
				.defineEnum("mana_net_split_mode", ManaNetSplitMode.RATIO);

		builder.pop();

		builder.push("visual");

		disableAnimations = builder.comment("禁用动画")
				.translation("arcanism.config.disable_animations")
				.define("disable_animations", false);

		alwaysShowTooltip = builder.comment("始终展开物品提示框",
						"开启后不再需要按住 Shift/Alt/Tab/Ctrl, 物品提示框会直接显示全部信息")
				.translation("arcanism.config.always_show_tooltip")
				.define("always_show_tooltip", false);

		builder.pop();

		builder.push("network");

		clientSideInterpolation = builder.comment("启用服务端数据的客户端插值",
						"启用插值后不会改变服务端的数据回传时间, 只是以数据延迟为代价平滑数据值")
				.translation("arcanism.config.client_side_interpolation")
				.define("client_side_interpolation", false);

		clientInterpolationWindow = builder.comment("客户端插值时间窗口",
						"在多长的时间范围内平滑服务端数据(刻)")
				.translation("arcanism.config.client_interpolation_window")
				.defineInRange("client_interpolation_window", 15, 1, Integer.MAX_VALUE);

		serverDataSyncInterval = builder.comment("服务端数据回传间隔",
						"改变服务端多数数据(机器魔力/工作进度等)的同步间隔(刻). 可能会对网络有一定影响")
				.translation("arcanism.config.server_data_sync_interval")
				.defineInRange("server_data_sync_interval", 15, 1, Integer.MAX_VALUE);

		builder.pop();
	}

	public enum ManaNetSplitMode {
		HALF,
		NODE_RATIO,
		RATIO,
		LARGEST
	}
}
