package ivory.kontsthetics.client.renderer;

public class CameraShakeHandler {

    private static int remainingTicks;
    private static float strength;
    private static int initialDuration;
    private static float initialStrength;

    public static void shake(float newStrength, int duration) {
        strength = Math.max(strength, newStrength);
        remainingTicks = Math.max(remainingTicks, duration);

        initialDuration = duration;
        initialStrength = newStrength;
    }

    public static void tick() {
        if (remainingTicks > 0) {
            remainingTicks--;
            float t = remainingTicks / (float)initialDuration;
            strength = initialStrength * t;

            if (remainingTicks <= 0) {
                strength = 0;
            }
        }
    }

    public static float getStrength() {
        return strength;
    }

    public static boolean isShaking() {
        return remainingTicks > 0;
    }
}