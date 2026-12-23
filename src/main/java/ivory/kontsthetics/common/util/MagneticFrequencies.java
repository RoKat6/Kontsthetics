package ivory.kontsthetics.common.util;

import ivory.kontsthetics.common.Kontsthetics;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public final class MagneticFrequencies {
    private static final Map<Identifier, Predicate<Entity>> FREQUENCIES = new LinkedHashMap<>();

    static {
        register(Kontsthetics.id("dropped_items"), entity -> entity instanceof ItemEntity);
        register(Kontsthetics.id("experience_orbs"), entity -> entity instanceof ExperienceOrbEntity);
        register(Kontsthetics.id("projectiles"), entity -> entity instanceof ProjectileEntity);
    }

    private MagneticFrequencies() {
    }

    public static void register(Identifier id, Predicate<Entity> predicate) {
        FREQUENCIES.put(id, predicate);
    }

    public static Predicate<Entity> get(Identifier id) {
        return FREQUENCIES.get(id);
    }

    public static List<Identifier> getIds() {
        return new ArrayList<>(FREQUENCIES.keySet());
    }
}