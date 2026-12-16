package com.villagerlock.compat;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public final class VersionCompat implements CompatHelper {
	@Override
	public String getCompatVersion() {
		return "26.4";
	}

	@Override
	public BlockBehaviour.Properties withWoodSound(BlockBehaviour.Properties properties) {
		return properties.sound(BlockSoundSets.WOOD);
	}

	@Override
	public FluidState getWaterSourceFluidState() {
		return Fluids.WATER.getSource();
	}
}