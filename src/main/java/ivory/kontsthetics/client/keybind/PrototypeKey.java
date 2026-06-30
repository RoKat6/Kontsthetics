package ivory.kontsthetics.client.keybind;

import ivory.kontsthetics.client.ClientAnimation;
import ivory.kontsthetics.common.accessory.AccessoryUtil;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.network.C2S.AnimationStartC2SPacket;
import ivory.kontsthetics.common.network.C2S.PrototypeLaunchC2SPacket;
import ivory.kontsthetics.common.network.C2S.PrototypeSoundStartC2S;
import ivory.kontsthetics.common.sound.ModSounds;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class PrototypeKey {

    private static final int MAX_CHARGE = 100;
    private static final int CHARGE_RATE = 2;

    private static int charge = 0;

    private static boolean wasHolding = false;

    private static LivingEntity lockedTarget = null;

    private enum State {
        IDLE,
        CHARGING,
        PUNCHING,
        UNPUNCHING
    }

    private static State state = State.IDLE;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(PrototypeKey::tick);
    }

    private static void tick(MinecraftClient client) {
        if (client.player == null) return;

        if (!isWearingPrototype(client)) {
            return;
        }

        boolean holding = ModKeybinds.PROTOTYPE_KEY.isPressed();

        updateTarget(client);

        switch (state) {

            case IDLE -> {
                if (hasValidTarget(client) && holding) {
                    handleIdle(holding);
                }
            }

            case CHARGING -> handleCharging(client, holding);

            case PUNCHING -> handlePunching(client);

            case UNPUNCHING -> handleUnpunch();
        }

        wasHolding = holding;
    }

    // ----------------------------
    // TARGET
    // ----------------------------

    private static void updateTarget(MinecraftClient client) {
        Entity hit = client.targetedEntity;

        if (hit instanceof LivingEntity living) {
            lockedTarget = living;
        } else {
            lockedTarget = null;
        }
    }

    private static boolean hasValidTarget(MinecraftClient client) {
        Entity hit = client.targetedEntity;

        if (!(hit instanceof LivingEntity living)) return false;

        ChainedComponent component = KontstheticsComponents.CHAINED.get(living);
        return component.isChained();
    }

    // ----------------------------
    // STATES
    // ----------------------------

    private static void handleIdle(boolean holding) {
        if (!holding) return;

        charge = 0;
        state = State.CHARGING;
        ClientAnimation.play("charge");

        playSound(ModSounds.CHARGE_PROTOTYPE, 1f ,1f);
    }

    private static void playSound(SoundEvent soundEvent, float volume, float pitch) {


        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeIdentifier(soundEvent.getId());
        buf.writeFloat(volume);
        buf.writeFloat(pitch);

        ClientPlayNetworking.send(PrototypeSoundStartC2S.ID, buf);
    }

    private static void handleCharging(MinecraftClient client, boolean holding) {

        if (!holding) {
            if (wasHolding && charge >= MAX_CHARGE) {
                state = State.PUNCHING;
                ClientAnimation.play("punch");

                PacketByteBuf buf = PacketByteBufs.create();
                buf.writeInt(lockedTarget.getId());

                ClientPlayNetworking.send(PrototypeLaunchC2SPacket.ID, buf);
            } else {
                resetCharge();
                ClientAnimation.stop();
                state = State.IDLE;
            }
            return;
        }

        charge = Math.min(MAX_CHARGE, charge + CHARGE_RATE);

        if (charge % 10 == 0) {
            client.player.sendMessage(
                    Text.literal("Charging: " + charge + "%"),
                    true
            );
        }
    }

    private static void handlePunching(MinecraftClient client) {
        boolean sneaking = client.options.sneakKey.isPressed();
        if (sneaking) {
            state = State.UNPUNCHING;
            ClientAnimation.play("unpunch");
            playSound(ModSounds.WINDDOWN_PROTOTYPE, 1f ,1f);
        }
    }

    private static void handleUnpunch() {
        resetCharge();
        ClientAnimation.play("unpunch");
        state = State.IDLE;

    }

    private static void resetCharge() {
        charge = 0;
    }

    // ----------------------------
    // EQUIPMENT
    // ----------------------------

    private static boolean isWearingPrototype(MinecraftClient client) {
        return AccessoryUtil.accessoryEquipped(
                client.player,
                ModItems.PROTOTYPE.getDefaultStack())
                || AccessoryUtil.accessoryEquipped(
                client.player,
                ModItems.BROKEN_PROTOTYPE.getDefaultStack()
        );
    }
}