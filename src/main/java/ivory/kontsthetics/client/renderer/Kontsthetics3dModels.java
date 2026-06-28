package ivory.kontsthetics.client.renderer;

import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class Kontsthetics3dModels {
    public static final Map<Item, Function<ModelTransformationMode, ModelIdentifier>> MODEL_TRANSFORM_MAP = new HashMap<>();

    public static void registerDefaultInventoryItem(Item... items) {
        for (Item item : items) {
            Identifier baseId = Registries.ITEM.getId(item);
            Identifier modelId = new Identifier(baseId.getNamespace(), baseId.getPath() + "_inventory");

            MODEL_TRANSFORM_MAP.put(item,
                    mode -> mode != ModelTransformationMode.THIRD_PERSON_RIGHT_HAND ? new ModelIdentifier(modelId, "inventory") : null
            );
        }
    }

    public static void registerModelTransformation(Item item, Function<ModelTransformationMode, ModelIdentifier> modelIdentifierFunction) {
        MODEL_TRANSFORM_MAP.put(item, modelIdentifierFunction);
    }


}
