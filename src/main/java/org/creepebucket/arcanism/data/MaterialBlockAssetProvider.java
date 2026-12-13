package org.creepebucket.arcanism.data;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import org.creepebucket.arcanism.utils.registry.MaterialRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.creepebucket.arcanism.Arcanism.MODID;

/**
 * 为材料方块生成 blockstate、block model、item model 与 client items
 */
public class MaterialBlockAssetProvider extends AbstractAssetProvider {

    public MaterialBlockAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        List<CompletableFuture<?>> futures = new ArrayList<>();

        for (var variant : MaterialRegistry.BLOCK_VARIANTS) {
            var block = variant.block().value();
            if (!BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(MODID)) continue;
            String name = BuiltInRegistries.BLOCK.getKey(block).getPath();

            JsonObject modelRef = new JsonObject();
            modelRef.addProperty("model", MODID + ":block/" + name);
            JsonObject variantJson = new JsonObject();
            variantJson.add("", modelRef);
            JsonObject blockstate = new JsonObject();
            blockstate.add("variants", variantJson);
            futures.add(save_blockstate(cache, name, blockstate));

            JsonObject textures = new JsonObject();
            textures.addProperty("all", MODID + ":block/" + name);
            JsonObject blockModel = new JsonObject();
            blockModel.addProperty("parent", "minecraft:block/cube_all");
            blockModel.add("textures", textures);
            futures.add(save_block_model(cache, name, blockModel));

            JsonObject itemModel = new JsonObject();
            itemModel.addProperty("parent", MODID + ":block/" + name);
            futures.add(save_item_model(cache, name, itemModel));

            JsonObject itemRef = new JsonObject();
            itemRef.addProperty("type", "minecraft:model");
            itemRef.addProperty("model", MODID + ":item/" + name);
            JsonObject clientItem = new JsonObject();
            clientItem.add("model", itemRef);
            futures.add(save_item(cache, name, clientItem));
        }

        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Material Block Assets";
    }
}
