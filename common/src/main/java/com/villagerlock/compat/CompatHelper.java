package com.villagerlock.compat;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FluidState;

public interface CompatHelper {
	String getCompatVersion();

	BlockBehaviour.Properties withWoodSound(BlockBehaviour.Properties properties);

	FluidState getWaterSourceFluidState();
}