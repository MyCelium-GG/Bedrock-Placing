package my.celium.org.bedrockplacing.compat;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Calls that differ between Minecraft lines (this copy: 26.1 to 26.3). */
public final class Compat {
    private Compat() {
    }

    /** The sound of placing {@code state}, or {@code null} if it has none. */
    public static SoundEvent placeSound(Level level, BlockState state) {
        return state.getSoundType().getPlaceSound();
    }
}
