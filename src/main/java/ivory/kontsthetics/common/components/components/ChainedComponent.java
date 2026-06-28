package ivory.kontsthetics.common.components.components;

import dev.onyxstudios.cca.api.v3.component.ComponentV3;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.nbt.NbtCompound;

public class ChainedComponent implements ComponentV3, AutoSyncedComponent {

    private boolean trapped = false;

    public ChainedComponent(LivingEntity entity) {
        this.trapped = false;
    }

    public boolean isChained() {
        return trapped;
    }

    public void setChained() {
        this.trapped = true;
    }

    public void release() {
        this.trapped = false;
    }

    public void sync(LivingEntity entity){
        KontstheticsComponents.CHAINED.sync(entity);
    }

    @Override
    public void readFromNbt(NbtCompound tag) {
        this.trapped = tag.getBoolean("trapped");
    }

    @Override
    public void writeToNbt(NbtCompound tag) {
        tag.putBoolean("trapped", trapped);
    }
}