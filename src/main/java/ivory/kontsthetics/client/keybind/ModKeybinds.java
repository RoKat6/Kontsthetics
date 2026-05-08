package ivory.kontsthetics.client.keybind;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {

    public static KeyBinding PROTOTYPE_KEY =
            registerKeybind("key.kontsthetics.prototype", GLFW.GLFW_KEY_R, "category.kontsthetics");

    public static KeyBinding registerKeybind(String name, int key, String category) {
        return KeyBindingHelper.registerKeyBinding(
                new KeyBinding(name, InputUtil.Type.KEYSYM, key, category)
        );
    }

    public static void init() {
        PrototypeKey.init();
    }
}