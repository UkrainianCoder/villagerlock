package com.villagerlock.blocks.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class VillagerPostBlockEntity extends AbstractVillagerPostBlockEntity {
	public VillagerPostBlockEntity(BlockPos pos, BlockState state) {
		super(pos, state);
	}

	@Override
	public @NonNull CompoundTag getUpdateTag(HolderGetter.@NonNull Provider registries) {
		return saveCustomOnly(registries);
	}
}
