package ivory.kontsthetics.client.renderer;

import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class KontstheticsModels {
    public static final Map<Item, Function<ModelTransformationMode, ModelIdentifier>> MODEL_TRANSFORM_MAP = new HashMap<>();

    public static void registerDefault3DItem(Item... items) {
        for (Item item : items) {
            var itemId = Registries.ITEM.getId(item).withPath(path -> path + "_3d");
            MODEL_TRANSFORM_MAP.put(item, mode -> mode != ModelTransformationMode.GUI ? new ModelIdentifier(itemId, "inventory") : null);
        }
    }

    public static void registerModelTransformation(Item item, Function<ModelTransformationMode, ModelIdentifier> modelIdentifierFunction) {
        MODEL_TRANSFORM_MAP.put(item, modelIdentifierFunction);
    }
}
