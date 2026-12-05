package my.celium.org.bedrockplacing.compat;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Calls that differ between Minecraft lines (this copy: 26.4, block sounds are data-driven sets). */
public final class Compat {
    private Compat() {
    }

    /** The sound of placing {@code state}, or {@code null} if it has none. */
    public static SoundEvent placeSound(Level level, BlockState state) {
        return state.getSounds(level).placeSound().map(Holder::value).orElse(null);
    }
}
