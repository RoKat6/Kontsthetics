package ivory.kontsthetics.client;

import dev.kosmx.playerAnim.api.layered.AnimationStack;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.modifier.SpeedModifier;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import ivory.kontsthetics.common.Kontsthetics;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;

public class KontstheticsClientAnimation {

    private static final int LAYER = 10;

    public static void play(AbstractClientPlayerEntity player, String id, int elapsedTicks) {

        AnimationStack stack = PlayerAnimationAccess.getPlayerAnimLayer(player);
        if (stack == null) return;

        Identifier animationId = new Identifier("kontsthetics", id);

        var animation = PlayerAnimationRegistry.getAnimation(animationId);
        if (animation == null) {
            System.out.println("Failed to load animation: " + animationId);
            return;
        }

        stack.removeLayer(LAYER);

        KeyframeAnimationPlayer anim = new KeyframeAnimationPlayer(animation);

        SpeedModifier speed = new SpeedModifier(2.5f);
        speed.setAnim(anim);

        stack.addAnimLayer(LAYER, speed);

        for (int i = 0; i < elapsedTicks; i++) {
            anim.tick();
        }
    }

    public static void stop(AbstractClientPlayerEntity player) {
        AnimationStack stack = PlayerAnimationAccess.getPlayerAnimLayer(player);
        if (stack == null) return;

        stack.removeLayer(LAYER);

        Kontsthetics.LOGGER.info("Stopped Animation");
    }
}