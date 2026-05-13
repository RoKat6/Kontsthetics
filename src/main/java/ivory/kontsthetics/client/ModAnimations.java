package ivory.kontsthetics.client;

import dev.kosmx.playerAnim.api.layered.AnimationStack;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.modifier.SpeedModifier;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;

public class ModAnimations {

    private static final int LAYER = 10;

    private static void play(Identifier id, boolean loop) {
        AbstractClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;

        AnimationStack stack = PlayerAnimationAccess.getPlayerAnimLayer(player);
        if (stack == null) return;

        var animation = PlayerAnimationRegistry.getAnimation(id);
        if (animation == null) {
            System.out.println("Failed to load animation: " + id);
            return;
        }

        stack.removeLayer(LAYER);

        KeyframeAnimationPlayer animPlayer = new KeyframeAnimationPlayer(animation);

        SpeedModifier speed = new SpeedModifier(2.5f);
        speed.setAnim(animPlayer);

        stack.addAnimLayer(LAYER, speed);
    }

    public static void playCharge() {
        play(new Identifier("kontsthetics", "charge"), true);
    }

    public static void playPunch() {
        play(new Identifier("kontsthetics", "punch"), false);
    }

    public static void playUnPunch() {
        play(new Identifier("kontsthetics", "unpunch"), false);
    }

    public static void playChained() {
        play(new Identifier("kontsthetics", "chained"), false);
    }

    public static void stopAll() {
        AbstractClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;

        AnimationStack stack = PlayerAnimationAccess.getPlayerAnimLayer(player);
        if (stack == null) return;

        stack.removeLayer(LAYER);
    }
}