package io.github.piratiksss.lavalifecycle.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.LavaFluid;
import io.github.piratiksss.lavalifecycle.config.LavaLifecycleConfig;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LavaFluid.class)
public abstract class LavaFluidMixin {

    @Inject(
        method = "randomTick",
        at = @At("TAIL")
    )
    private void lavalifecycle$freezeSource(
            Level level,
            BlockPos pos,
            FluidState state,
            RandomSource random,
            CallbackInfo ci
    ) {

        // Work only on server
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        // Only freeze lava in the Overworld by default
        if (LavaLifecycleConfig.OVERWORLD_ONLY.get()
                && !level.dimension().equals(Level.OVERWORLD)) {
            return;
        }

        // Only vanilla lava source blocks
        if (!state.isSourceOfType(Fluids.LAVA)) {
            return;
        }

        // Check whether lava freezing is enabled
        if (!LavaLifecycleConfig.ENABLED.get()) {
            return;
        }

        // Read configured chance
        int chance = LavaLifecycleConfig.FREEZE_CHANCE.get();

        // Check random chance
        if (random.nextInt(chance) != 0) {
            return;
        }

        // Another checking block
        if (!serverLevel.getBlockState(pos).is(Blocks.LAVA)) {
            return;
        }

        // into obsidian
        serverLevel.setBlock(
            pos,
            Blocks.OBSIDIAN.defaultBlockState(),
            3
        );
    }
}
